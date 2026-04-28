# Quarkus DDD Starter

Opinionated Quarkus + Kotlin project template following Clean Architecture and DDD patterns.

## Stack

- **Quarkus** (Lambda HTTP) + **Kotlin**
- **DynamoDB** (via DynamoDB Enhanced Client)
- **Arrow** for typed errors
- **Kotest** for tests
- Multi-module Gradle build (Clean Architecture layers)

## Module structure

```
common/types          — shared DDD base types (AggregateRoot, ValueObject, DomainEvent, …)
<artifactId>/domain   — pure domain logic, no framework dependencies
<artifactId>/usecase  — application services / use case orchestration
<artifactId>/rest     — REST adapters (JAX-RS resources)
<artifactId>/persistence-dynamodb — DynamoDB adapter
<artifactId>/application          — Quarkus bootstrap, CDI configuration
```

## Usage

### Option A — shell script

```bash
./init.sh --groupId com.example --artifactId myservice
# Output written to ../myservice by default; override with --output /path/to/dir
```

### Option B — Gradle task

```bash
./gradlew generate -PgroupId=com.example -PartifactId=myservice
# Optional: -Poutput=/absolute/path/to/output
```

### Start the generated project

```bash
cd ../myservice          # (or your --output path)
./scripts/infra.sh       # DynamoDB Local + Ollama via Docker
./scripts/backend.sh     # Quarkus dev mode (hot reload)
```

## Local dev requirements

- Docker
- JDK 21+
- AWS CLI (for DynamoDB table init)
