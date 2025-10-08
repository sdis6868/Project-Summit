# -----------------------------
# Build Stage
# -----------------------------
FROM node:22 AS build
WORKDIR /app
COPY package*.json ./
RUN npm install --production

COPY . .

# -----------------------------
# Run Stage
# -----------------------------
FROM node:22-slim

WORKDIR /app
COPY --from=build /app /app
EXPOSE 4000
CMD ["node", "index.js"]
