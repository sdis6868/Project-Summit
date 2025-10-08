#!/bin/bash
set -ex  # -e stops on error, -x prints commands as they run

echo "Stopping and removing Cart Service..."
podman stop cart_service || true
podman rm cart_service || true

echo "Stopping and removing Product Service..."
podman stop product_service || true
podman rm product_service || true

echo "Stopping and removing Search Service..."
podman stop search_service || true
podman rm search_service || true

echo "Stopping and removing User Service..."
podman stop user_service || true
podman rm user_service || true

echo "Stopping and removing bff Service..."
podman stop bff-service || true
podman rm bff-service || true

echo "All services cleaned up!"
