#!/usr/bin/env bash

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

echo ""
echo "======================================"
echo "        Quarkus Environment"
echo "======================================"
echo ""
echo "1) Local"
echo "2) Dev"
echo "3) Test"
echo ""

read -rp "Select environment: " option

case "$option" in
    1)
        PROFILE="local"
        ENV_FILE="$ROOT_DIR/.env/.env.local"
        COMMAND="./mvnw quarkus:dev -Dquarkus.profile=local"
        ;;
    2)
        PROFILE="dev"
        ENV_FILE="$ROOT_DIR/.env/.env.dev"
        COMMAND="./mvnw quarkus:dev"
        ;;
    3)
        PROFILE="test"
        ENV_FILE="$ROOT_DIR/.env/.env.test"
        COMMAND="./mvnw test"
        ;;
    *)
        echo "❌ Invalid option."
        exit 1
        ;;
esac

if [[ ! -f "$ENV_FILE" ]]; then
    echo "❌ Environment file not found:"
    echo "   $ENV_FILE"
    exit 1
fi

echo ""
echo "📦 Loading environment: $PROFILE"
echo ""

# Exporta automáticamente todas las variables del .env
set -a
source "$ENV_FILE"
set +a

echo ""
echo "========== Variables cargadas =========="
env | grep -E '^(DB_|HTTP_|QUARKUS_)' | sort
echo "========================================"
echo ""

echo "--------------------------------------"
echo "Profile      : $PROFILE"
echo "DB Host      : ${DB_HOST:-N/A}"
echo "DB Port      : ${DB_PORT:-N/A}"
echo "DB Name      : ${DB_NAME:-N/A}"
echo "GRPC Port    : ${GRPC_PORT:-N/A}"
echo "GRPC Host    : ${GRPC_HOST:-N/A}"
echo "--------------------------------------"
echo ""

echo "🚀 Starting Quarkus..."
echo ""

exec $COMMAND
