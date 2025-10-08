#!/bin/bash
set -e

echo "Stopping containers..."
podman stop users-db products-db cart-db elasticsearch s3 || true

echo "Removing containers..."
podman rm users-db products-db cart-db elasticsearch s3 || true

echo "Removing volumes..."
podman volume rm users-db-data products-db-data cart-db-data elasticsearch-data minio_data|| true

echo "Cleanup completed! Containers and volumes removed, images remain intact."

