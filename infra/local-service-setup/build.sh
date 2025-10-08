#!/bin/bash
set -ex

echo "Building Cart Service..."
podman build --no-cache -f ../../services/cart_service/Dockerfile -t cart_service:1.0 ../../services/cart_service/

echo "Building Products Service..."
podman build --no-cache -f ../../services/product_service/Dockerfile -t product_service:1.0 ../../services/product_service/

echo "Building Search Service..."
podman build --no-cache -f ../../services/search_service/Dockerfile -t search_service:1.0 ../../services/search_service/

echo "Building User Service..."
podman build --no-cache -f ../../services/user_service/Dockerfile -t user_service:1.0 ../../services/user_service/

echo "Building BFF Service..."
podman build --no-cache -f ../../services/bff-service/Dockerfile -t bff-service:1.0 ../../services/bff-service/

echo "All images built successfully!"
