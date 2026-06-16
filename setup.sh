#!/bin/bash

# Script para setup local do YouTube Music Player

set -e

echo "=========================================="
echo "Setup - YouTube Music Player"
echo "=========================================="
echo ""

# Verificar Docker
if ! command -v docker &> /dev/null; then
    echo "❌ Docker não está instalado!"
    echo "Instale Docker em: https://www.docker.com/products/docker-desktop"
    exit 1
fi

if ! command -v docker-compose &> /dev/null; then
    echo "❌ Docker Compose não está instalado!"
    exit 1
fi

echo "✅ Docker encontrado"
echo ""

# Iniciar containers
echo "🚀 Iniciando PostgreSQL e Redis..."
docker-compose up -d

echo "⏳ Aguardando PostgreSQL ficar pronto..."
sleep 5

echo ""
echo "=========================================="
echo "✅ Setup Completo!"
echo "=========================================="
echo ""
echo "Serviços rodando:"
echo "  📊 PostgreSQL: localhost:5432"
echo "  🔴 Redis: localhost:6379"
echo "  🖥️  pgAdmin: http://localhost:5050"
echo ""
echo "Credenciais PostgreSQL:"
echo "  Username: postgres"
echo "  Password: postgres"
echo "  Database: youtube_music"
echo ""
echo "Próximos passos:"
echo "  1. cd backend"
echo "  2. ./gradlew bootRun"
echo ""
echo "A API estará disponível em: http://localhost:8080"
echo ""
