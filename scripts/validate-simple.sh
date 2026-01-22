#!/bin/bash

# Script de validación simplificado (sin dependencias de jq)

API_BASE="http://localhost:8080/api/v1"
FRONTEND_URL="http://localhost:3000"

echo "=========================================="
echo "  AXIOM Validator - Validación Rápida"
echo "=========================================="
echo ""

# Colores
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m'

check_endpoint() {
    local url=$1
    local description=$2
    
    echo -n "  $description... "
    if curl -s -f "$url" > /dev/null 2>&1; then
        echo -e "${GREEN}✓ OK${NC}"
        return 0
    else
        echo -e "${RED}✗ FALLO${NC}"
        return 1
    fi
}

echo "=== 1. Servicios ==="
check_endpoint "$API_BASE/projects" "Backend API"
check_endpoint "$FRONTEND_URL" "Frontend"

echo ""
echo "=== 2. Configuration-as-Code ==="
echo -n "  Roadmaps disponibles... "
roadmaps_response=$(curl -s "$API_BASE/roadmaps")
if echo "$roadmaps_response" | grep -q "content"; then
    echo -e "${GREEN}✓ OK${NC}"
else
    echo -e "${YELLOW}⚠ Verificar${NC}"
fi

echo -n "  Roadmap BudgetPro... "
budgetpro_response=$(curl -s "$API_BASE/roadmaps/budgetpro-construction")
if echo "$budgetpro_response" | grep -q "modules"; then
    echo -e "${GREEN}✓ OK${NC}"
else
    echo -e "${RED}✗ No encontrado${NC}"
fi

echo ""
echo "=== 3. Endpoints API ==="
check_endpoint "$API_BASE/projects" "GET /projects"
check_endpoint "$API_BASE/roadmaps" "GET /roadmaps"
check_endpoint "http://localhost:8080/swagger-ui/index.html" "Swagger UI"

echo ""
echo "=== 4. Procesos ==="
if pgrep -f PersistenceApplication > /dev/null; then
    echo -e "  Backend: ${GREEN}✓ Corriendo${NC}"
else
    echo -e "  Backend: ${RED}✗ No corriendo${NC}"
fi

if pgrep -f vite > /dev/null; then
    echo -e "  Frontend: ${GREEN}✓ Corriendo${NC}"
else
    echo -e "  Frontend: ${YELLOW}⚠ No corriendo${NC}"
fi

echo ""
echo "=========================================="
echo "  URLs de Acceso"
echo "=========================================="
echo "  Frontend:    $FRONTEND_URL"
echo "  Backend:    http://localhost:8080"
echo "  Swagger:    http://localhost:8080/swagger-ui/index.html"
echo "  H2 Console: http://localhost:8080/h2-console"
echo ""
