#!/bin/bash
set -ex  # -e stops on error, -x prints commands as they run

echo "Building Users DB..."
podman build -f Dockerfile.users-db -t users-db:1.0 .

echo "Building Products DB..."
podman build -f Dockerfile.products-db -t products-db:1.0 .

echo "Building Cart DB..."
podman build -f Dockerfile.cart-db -t cart-db:1.0 .

echo "Building S3..."
podman build -f Dockerfile.s3 -t s3:1.0 .

echo "Building Elasticsearch..."
podman build --tls-verify=false -f Dockerfile.elasticsearch -t elasticsearch:1.0 .


echo "All images built successfully!"

