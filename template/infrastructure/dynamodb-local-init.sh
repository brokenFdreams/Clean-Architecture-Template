#!/bin/bash

# Script to initialize DynamoDB local with tables and seed data

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

docker-compose up -d

echo "Waiting for DynamoDB Local to start..."
sleep 10

echo "Creating tables in DynamoDB Local..."

aws dynamodb create-table \
    --table-name {{ARTIFACT_ID}} \
    --attribute-definitions \
        AttributeName=pk,AttributeType=S \
        AttributeName=sk,AttributeType=S \
    --key-schema \
        AttributeName=pk,KeyType=HASH \
        AttributeName=sk,KeyType=RANGE \
    --provisioned-throughput \
        ReadCapacityUnits=5,WriteCapacityUnits=5 \
    --endpoint-url http://localhost:8000 \
    --region eu-west-1 \
    --profile local \
    --no-cli-pager

echo "Tables created successfully!"
