#!/bin/bash
set -e

NETWORK="service-network"

echo "Running Users DB..."
podman run -d --name users-db \
  --network $NETWORK \
  -p 30033:5432 \
  -v users-db-data:/var/lib/postgresql/data \
  users-db:1.0

echo "Running Products DB..."
podman run -d --name products-db \
  --network $NETWORK \
  -p 30034:5432 \
  -v products-db-data:/var/lib/postgresql/data \
  products-db:1.0

echo "Running Cart DB..."
podman run -d --name cart-db \
  --network $NETWORK \
  -p 30035:5432 \
  -v cart-db-data:/var/lib/postgresql/data \
  cart-db:1.0

echo "Running S3..."
podman run -d --name s3 \
  --network $NETWORK \
  -p 9001:9000 \
  -p 9002:9001 \
  -v s3-data:/data \
  s3:1.0


echo "Running Elasticsearch..."
podman run -d --name elasticsearch \
  --network $NETWORK \
  -p 39200:9200 -p 39300:9300 \
  -v elasticsearch-data:/usr/share/elasticsearch/data \
  elasticsearch:1.0

echo "All containers are up and running!"
