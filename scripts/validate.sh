#!/bin/bash

# Script de validación automatizada para AXIOM Validator
# Uso: ./scripts/validate.sh

set -e

API_BASE="http://localhost:8080/api/v1"
FRONTEND_URL="http://localhost:3000"

echo "=========================================="
echo "  AXIOM Validator - Validación del Sistema"
echo "=========================================="
echo ""

# Colores para output
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Función para verificar endpoint
check_endpoint() {
    local url=$1
    local description=$2
    
    echo -n "Verificando $description... "
    if curl -s -f "$url" > /dev/null 2>&1; then
        echo -e "${GREEN}✓${NC}"
        return 0
    else
        echo -e "${RED}✗${NC}"
        return 1
    fi
}

# Función para verificar JSON response
check_json() {
    local url=$1
    local description=$2
    
    echo -n "Verificando $description... "
    response=$(curl -s "$url" 2>&1)
    if echo "$response" | jq . > /dev/null 2>&1; then
        echo -e "${GREEN}✓${NC}"
        return 0
    else
        echo -e "${RED}✗${NC} - Respuesta: $response"
        return 1
    fi
}

echo "=== 1. Verificación de Servicios ==="
echo ""

# Verificar backend
if check_endpoint "$API_BASE/projects" "Backend API"; then
    BACKEND_OK=true
else
    BACKEND_OK=false
    echo -e "${RED}ERROR: Backend no está disponible${NC}"
    echo "   Ejecuta: cd axiom-persistence && mvn spring-boot:run"
    exit 1
fi

# Verificar frontend
if check_endpoint "$FRONTEND_URL" "Frontend"; then
    FRONTEND_OK=true
else
    FRONTEND_OK=false
    echo -e "${YELLOW}ADVERTENCIA: Frontend no está disponible${NC}"
    echo "   Ejecuta: cd web-ui && npm run dev"
fi

echo ""
echo "=== 2. Configuration-as-Code (Domain-Agnostic) ==="
echo ""

# Verificar roadmaps disponibles
echo "2.1. Verificando roadmaps disponibles..."
roadmaps=$(curl -s "$API_BASE/roadmaps" | jq -r '.content | length')
if [ "$roadmaps" -gt 0 ]; then
    echo -e "   ${GREEN}✓${NC} $roadmaps roadmap(s) disponible(s)"
    curl -s "$API_BASE/roadmaps" | jq -r '.content[] | "   - \(.id): \(.name)"'
else
    echo -e "   ${YELLOW}⚠${NC} No hay roadmaps en la base de datos"
    echo "   Los roadmaps se cargan desde el filesystem si no están en BD"
fi

# Verificar roadmap BudgetPro
echo ""
echo "2.2. Verificando roadmap BudgetPro..."
if curl -s "$API_BASE/roadmaps/budgetpro-construction" | jq . > /dev/null 2>&1; then
    modules=$(curl -s "$API_BASE/roadmaps/budgetpro-construction" | jq -r '.modules | length')
    echo -e "   ${GREEN}✓${NC} Roadmap BudgetPro disponible con $modules módulos"
else
    echo -e "   ${RED}✗${NC} Roadmap BudgetPro no encontrado"
    echo "   Verifica que existe: axiom-domain-loader/src/main/resources/budgetpro-construction.json"
fi

# Crear proyecto de prueba
echo ""
echo "2.3. Creando proyecto de prueba..."
project_response=$(curl -s -X POST "$API_BASE/projects" \
    -H "Content-Type: application/json" \
    -d '{
        "name": "Test Multi-Domain",
        "repositoryUrl": "https://github.com/example/test",
        "roadmapId": "budgetpro-construction"
    }')

if echo "$project_response" | jq -e '.id' > /dev/null 2>&1; then
    PROJECT_ID=$(echo "$project_response" | jq -r '.id')
    echo -e "   ${GREEN}✓${NC} Proyecto creado con ID: $PROJECT_ID"
else
    echo -e "   ${RED}✗${NC} Error al crear proyecto: $project_response"
    exit 1
fi

echo ""
echo "=== 3. BudgetPro - Sin Regresiones ==="
echo ""

# Verificar que el proyecto tiene el roadmap correcto
echo "3.1. Verificando roadmap del proyecto..."
project_roadmap=$(curl -s "$API_BASE/projects/$PROJECT_ID" | jq -r '.roadmapId')
if [ "$project_roadmap" = "budgetpro-construction" ]; then
    echo -e "   ${GREEN}✓${NC} Proyecto tiene roadmap correcto: $project_roadmap"
else
    echo -e "   ${RED}✗${NC} Roadmap incorrecto: $project_roadmap"
fi

echo ""
echo "=== 4. Sistema Standalone ==="
echo ""

# Verificar endpoints de validación
echo "4.1. Verificando endpoints de validación..."
check_endpoint "$API_BASE/validations" "Endpoint de validaciones"

# Verificar que se pueden listar proyectos
echo ""
echo "4.2. Verificando listado de proyectos..."
projects_count=$(curl -s "$API_BASE/projects" | jq -r '.totalElements')
echo -e "   ${GREEN}✓${NC} $projects_count proyecto(s) en el sistema"

echo ""
echo "=== 5. Estado del Despliegue ==="
echo ""

# Verificar procesos
echo "5.1. Verificando procesos activos..."
if pgrep -f PersistenceApplication > /dev/null; then
    echo -e "   ${GREEN}✓${NC} Backend (Spring Boot) corriendo"
else
    echo -e "   ${RED}✗${NC} Backend no está corriendo"
fi

if pgrep -f vite > /dev/null; then
    echo -e "   ${GREEN}✓${NC} Frontend (Vite) corriendo"
else
    echo -e "   ${YELLOW}⚠${NC} Frontend no está corriendo"
fi

# Verificar puertos
echo ""
echo "5.2. Verificando puertos..."
if netstat -tlnp 2>/dev/null | grep -q ":8080" || ss -tlnp 2>/dev/null | grep -q ":8080"; then
    echo -e "   ${GREEN}✓${NC} Puerto 8080 (Backend) en uso"
else
    echo -e "   ${RED}✗${NC} Puerto 8080 no está en uso"
fi

if netstat -tlnp 2>/dev/null | grep -q ":3000" || ss -tlnp 2>/dev/null | grep -q ":3000"; then
    echo -e "   ${GREEN}✓${NC} Puerto 3000 (Frontend) en uso"
else
    echo -e "   ${YELLOW}⚠${NC} Puerto 3000 no está en uso"
fi

# Verificar Swagger
echo ""
echo "5.3. Verificando documentación API..."
if check_endpoint "http://localhost:8080/swagger-ui/index.html" "Swagger UI"; then
    echo -e "   ${GREEN}✓${NC} Documentación disponible en http://localhost:8080/swagger-ui/index.html"
fi

echo ""
echo "=========================================="
echo "  Resumen de Validación"
echo "=========================================="
echo ""
echo "Backend: $([ "$BACKEND_OK" = true ] && echo -e "${GREEN}Operacional${NC}" || echo -e "${RED}No disponible${NC}")"
echo "Frontend: $([ "$FRONTEND_OK" = true ] && echo -e "${GREEN}Operacional${NC}" || echo -e "${YELLOW}No disponible${NC}")"
echo "Roadmaps: $roadmaps disponible(s)"
echo "Proyectos: $projects_count"
echo ""
echo "URLs:"
echo "  Frontend: $FRONTEND_URL"
echo "  Backend API: $API_BASE"
echo "  Swagger: http://localhost:8080/swagger-ui/index.html"
echo ""
echo "=========================================="
