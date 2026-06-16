#!/usr/bin/env bash
set -e

# Determine host and port from DB_URL if DB_HOST/DB_PORT are not set
if [ -z "$DB_HOST" ]; then
  DB_HOST=$(echo "$DB_URL" | sed -E 's#jdbc:postgresql://([^:/]+).*#\1#')
fi
if [ -z "$DB_PORT" ]; then
  DB_PORT=$(echo "$DB_URL" | sed -E 's#jdbc:postgresql://[^:]+:([0-9]+).*#\1#')
fi

DB_HOST=${DB_HOST:-localhost}
DB_PORT=${DB_PORT:-5432}

echo "Waiting for database $DB_HOST:$DB_PORT..."
while ! (echo > /dev/tcp/$DB_HOST/$DB_PORT) >/dev/null 2>&1; do
  sleep 1
done
echo "Database $DB_HOST:$DB_PORT is available. Starting application..."

exec java -jar /app/app.jar

