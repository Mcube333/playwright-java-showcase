#!/usr/bin/env bash
set -euo pipefail

DIR="${1:-_toolshop}"
cd "$DIR"

export SPRINT="${SPRINT:-sprint5}"
export DISABLE_LOGGING="${DISABLE_LOGGING:-true}"

docker compose -f docker-compose.yml up -d --force-recreate

echo "Waiting for MariaDB..."
for i in $(seq 1 30); do
  if docker compose -f docker-compose.yml exec -T mariadb mysqladmin ping -h localhost -u root -proot --silent 2>/dev/null; then
    echo "MariaDB is ready."
    break
  fi
  if [ "$i" -eq 30 ]; then
    echo "MariaDB failed to become ready."
    docker compose -f docker-compose.yml logs mariadb
    exit 1
  fi
  sleep 2
done

docker compose -f docker-compose.yml exec -T -u root laravel-api \
  sh -c "chmod -R 777 /var/www/storage /var/www/bootstrap/cache && composer install --no-dev --optimize-autoloader --ignore-platform-req=ext-ffi"

docker compose -f docker-compose.yml exec -T laravel-api \
  php artisan migrate:refresh --seed

echo "Waiting for Toolshop API and Angular UI..."
for i in $(seq 1 60); do
  api_code=$(curl -s -o /dev/null -w "%{http_code}" http://localhost:8091/products || true)
  ui_code=$(curl -s -o /dev/null -w "%{http_code}" http://localhost:4200 || true)
  if [ "$api_code" = "200" ] && [ "$ui_code" = "200" ]; then
    echo "Toolshop is ready (API=$api_code, UI=$ui_code)."
    exit 0
  fi
  sleep 5
done

echo "Toolshop failed to become ready within 5 minutes."
docker compose -f docker-compose.yml logs
exit 1
