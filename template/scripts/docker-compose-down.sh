#!/bin/bash

# Script to stop and clean up Docker Compose services

echo "Stopping Docker Compose services..."

# Navigate to infrastructure directory
cd infrastructure

# Stop services
docker-compose down

echo "Services stopped successfully!"

# Optional: Remove volumes to clean up data
if [ "$1" = "--clean" ]; then
    echo "Removing volumes and cleaning up data..."
    docker-compose down -v
    echo "Cleanup completed!"
fi

echo "Done!"