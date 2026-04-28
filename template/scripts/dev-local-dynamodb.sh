#!/bin/bash

# Script to start local development environment with DynamoDB

echo "Starting local development environment with DynamoDB..."

# Start Docker Compose services
echo "Starting Docker Compose services..."
cd infrastructure
./dynamodb-local-init.sh

# Return to project root
cd ..

# Start the CV Builder application with local profile
echo "Starting {{ARTIFACT_ID}} application with local profile..."
./scripts/dev-{{ARTIFACT_ID}}-local.sh

echo "Local development environment is ready!"
echo "DynamoDB Local is available at: http://localhost:8000"
echo "CV Builder API is available at: http://localhost:8080"
echo "Swagger UI is available at: http://localhost:8080/swagger-ui"