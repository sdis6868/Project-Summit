#!/bin/bash
set -ex  # stop on error, print commands

NETWORK="service-network"

echo "Running Cart Service..."
podman run -d --name cart-service \
  --network $NETWORK \
  -p 8081:8080 \
  -e GRAPHIQL_ENABLED=true \
  -e GRAPHIQL_MAPPING=/graphiql \
  -e SPRING_PROFILES_ACTIVE=prod \
  cart_service:1.0

echo "Running Products Service..."
podman run -d --name product-service \
  --network $NETWORK \
  -p 8082:8080 \
  -e GRAPHIQL_ENABLED=true \
  -e GRAPHIQL_MAPPING=/graphiql \
  -e SPRING_PROFILES_ACTIVE=prod \
  product_service:1.0

echo "Running Search Service..."
podman run -d --name search-service \
  --network $NETWORK \
  -p 8083:8080 \
  -e GRAPHIQL_ENABLED=true \
  -e GRAPHIQL_MAPPING=/graphiql \
  -e SPRING_PROFILES_ACTIVE=prod \
  search_service:1.0

echo "Running User Service..."
podman run -d --name user-service \
  --network $NETWORK \
  -p 8080:8080 \
  -e GRAPHIQL_ENABLED=true \
  -e GRAPHIQL_MAPPING=/graphiql \
  -e SPRING_PROFILES_ACTIVE=prod \
  user_service:1.0

echo "Running BFF Service..."
podman run -d --name bff-service \
  --network $NETWORK \
  -p 4000:4000 \
  bff-service:1.0


echo "All service containers are up and accessible on localhost!"
