#!/usr/bin/env bash
set -euo pipefail

# ---------------------------------------------------------------------------
# Quarkus DDD Starter — Project Generator
# Usage:
#   ./init.sh --groupId com.example --artifactId myservice [--output /path/to/output]
# ---------------------------------------------------------------------------

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

GROUP_ID=""
ARTIFACT_ID=""
OUTPUT=""

while [[ $# -gt 0 ]]; do
    case $1 in
        --groupId)   GROUP_ID="$2";   shift 2 ;;
        --artifactId) ARTIFACT_ID="$2"; shift 2 ;;
        --output)    OUTPUT="$2";     shift 2 ;;
        *) echo "Unknown argument: $1"; exit 1 ;;
    esac
done

[[ -z "$GROUP_ID" ]]    && echo "Error: --groupId is required"    && exit 1
[[ -z "$ARTIFACT_ID" ]] && echo "Error: --artifactId is required" && exit 1
OUTPUT="${OUTPUT:-$(dirname "$SCRIPT_DIR")/$ARTIFACT_ID}"

if [[ -e "$OUTPUT" ]]; then
    echo "Error: output directory already exists: $OUTPUT"
    exit 1
fi

GROUP_PATH=$(echo "$GROUP_ID" | tr '.' '/')

echo "Generating project:"
echo "  groupId    = $GROUP_ID"
echo "  artifactId = $ARTIFACT_ID"
echo "  output     = $OUTPUT"
echo ""

# ---------------------------------------------------------------------------
# 1. Copy template
# ---------------------------------------------------------------------------
cp -r "$SCRIPT_DIR/template/" "$OUTPUT"
cd "$OUTPUT"

# ---------------------------------------------------------------------------
# 2. Text substitution in all source files
# ---------------------------------------------------------------------------
# Detect sed in-place flag (BSD/macOS vs GNU/Linux)
if sed --version 2>/dev/null | grep -q GNU; then
    SED_INPLACE=(-i)
else
    SED_INPLACE=(-i '')
fi

find . -type f \( \
    -name "*.kt" -o -name "*.kts" -o -name "*.properties" \
    -o -name "*.yaml" -o -name "*.yml" -o -name "*.sh" \
    -o -name "*.md" -o -name "*.json" -o -name "*.xml" \
\) | grep -v '/build/' | while IFS= read -r f; do
    sed "${SED_INPLACE[@]}" \
        -e "s|{{GROUP_ID}}|$GROUP_ID|g" \
        -e "s|{{GROUP_PATH}}|$GROUP_PATH|g" \
        -e "s|{{ARTIFACT_ID}}|$ARTIFACT_ID|g" \
        "$f"
done

# ---------------------------------------------------------------------------
# 3. Rename source package directories: com/example → GROUP_PATH
#    Template uses com/example as the placeholder group path.
#    Process deepest paths first to avoid breaking parent references.
# ---------------------------------------------------------------------------
if [[ "$GROUP_PATH" != "com/example" ]]; then
    while IFS= read -r old_dir; do
        new_dir=$(echo "$old_dir" | sed "s|com/example|$GROUP_PATH|g")
        if [[ "$old_dir" != "$new_dir" ]] && [[ -d "$old_dir" ]]; then
            mkdir -p "$(dirname "$new_dir")"
            mv "$old_dir" "$new_dir"
        fi
    done < <(find . -type d | grep "com/example" | sort -r)
fi

# Remove leftover empty parent dirs
find . -type d -empty -not -name ".git" -delete 2>/dev/null || true

# ---------------------------------------------------------------------------
# 4. Rename artifact module directories: myservice → ARTIFACT_ID
#    Template uses myservice as the placeholder artifact name.
#    Rename source package dirs first, then the top-level module directory.
# ---------------------------------------------------------------------------
if [[ "$ARTIFACT_ID" != "myservice" ]]; then
    # Source package dirs inside kotlin source trees (deepest first)
    while IFS= read -r old_dir; do
        new_dir=$(echo "$old_dir" | sed "s|/myservice$|/$ARTIFACT_ID|")
        if [[ -d "$old_dir" ]]; then
            mkdir -p "$(dirname "$new_dir")"
            mv "$old_dir" "$new_dir"
        fi
    done < <(find . -type d -name "myservice" | sort -r)

    # Top-level module directory
    if [[ -d "myservice" ]]; then
        mv "myservice" "$ARTIFACT_ID"
    fi
fi

# ---------------------------------------------------------------------------
# 5. Make scripts executable
# ---------------------------------------------------------------------------
find . -name "*.sh" -exec chmod +x {} \;
chmod +x gradlew 2>/dev/null || true

echo ""
echo "Done! Project generated at: $OUTPUT"
echo ""
echo "Next steps:"
echo "  cd $OUTPUT"
echo "  ./scripts/infra.sh        # start DynamoDB Local + Ollama"
echo "  ./scripts/backend.sh      # start Quarkus dev mode"
