#!/bin/bash

# Script para levantar el sistema AXIOM Validator completamente
# Uso: ./start.sh [--build] [--stop] [--restart]

set -e

# Colores
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Directorios
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BACKEND_DIR="$SCRIPT_DIR/axiom-persistence"
FRONTEND_DIR="$SCRIPT_DIR/web-ui"
BACKEND_LOG="/tmp/axiom-backend.log"
FRONTEND_LOG="/tmp/axiom-frontend.log"
BACKEND_PID_FILE="/tmp/axiom-backend.pid"
FRONTEND_PID_FILE="/tmp/axiom-frontend.pid"

# Funciones
print_header() {
    echo -e "${BLUE}========================================${NC}"
    echo -e "${BLUE}  AXIOM Validator - Sistema de Inicio${NC}"
    echo -e "${BLUE}========================================${NC}"
    echo ""
}

check_dependencies() {
    echo -e "${YELLOW}Verificando dependencias...${NC}"
    
    # Java
    if ! command -v java &> /dev/null; then
        echo -e "${RED}✗ Java no encontrado. Instala Java 17 o superior.${NC}"
        exit 1
    fi
    JAVA_VERSION=$(java -version 2>&1 | head -1 | cut -d'"' -f2 | sed '/^1\./s///' | cut -d'.' -f1)
    if [ "$JAVA_VERSION" -lt 17 ]; then
        echo -e "${RED}✗ Java 17 o superior requerido. Versión actual: $JAVA_VERSION${NC}"
        exit 1
    fi
    echo -e "${GREEN}✓ Java encontrado${NC}"
    
    # Maven
    if ! command -v mvn &> /dev/null; then
        echo -e "${RED}✗ Maven no encontrado. Instala Maven.${NC}"
        exit 1
    fi
    echo -e "${GREEN}✓ Maven encontrado${NC}"
    
    # Node.js
    if ! command -v node &> /dev/null; then
        echo -e "${RED}✗ Node.js no encontrado. Instala Node.js.${NC}"
        exit 1
    fi
    echo -e "${GREEN}✓ Node.js encontrado${NC}"
    
    # npm
    if ! command -v npm &> /dev/null; then
        echo -e "${RED}✗ npm no encontrado. Instala npm.${NC}"
        exit 1
    fi
    echo -e "${GREEN}✓ npm encontrado${NC}"
    
    echo ""
}

stop_services() {
    echo -e "${YELLOW}Deteniendo servicios...${NC}"
    
    # Backend
    if [ -f "$BACKEND_PID_FILE" ]; then
        BACKEND_PID=$(cat "$BACKEND_PID_FILE")
        if ps -p "$BACKEND_PID" > /dev/null 2>&1; then
            echo -e "${YELLOW}Deteniendo backend (PID: $BACKEND_PID)...${NC}"
            kill "$BACKEND_PID" 2>/dev/null || true
            sleep 2
            if ps -p "$BACKEND_PID" > /dev/null 2>&1; then
                kill -9 "$BACKEND_PID" 2>/dev/null || true
            fi
        fi
        rm -f "$BACKEND_PID_FILE"
    fi
    
    # También buscar por nombre
    pkill -f "PersistenceApplication" 2>/dev/null || true
    
    # Frontend
    if [ -f "$FRONTEND_PID_FILE" ]; then
        FRONTEND_PID=$(cat "$FRONTEND_PID_FILE")
        if ps -p "$FRONTEND_PID" > /dev/null 2>&1; then
            echo -e "${YELLOW}Deteniendo frontend (PID: $FRONTEND_PID)...${NC}"
            kill "$FRONTEND_PID" 2>/dev/null || true
            sleep 1
            if ps -p "$FRONTEND_PID" > /dev/null 2>&1; then
                kill -9 "$FRONTEND_PID" 2>/dev/null || true
            fi
            rm -f "$FRONTEND_PID_FILE"
        fi
    fi
    
    # También buscar por nombre
    pkill -f "vite" 2>/dev/null || true
    
    echo -e "${GREEN}✓ Servicios detenidos${NC}"
    echo ""
}

check_port() {
    local port=$1
    if lsof -Pi :$port -sTCP:LISTEN -t >/dev/null 2>&1 || \
       netstat -tlnp 2>/dev/null | grep -q ":$port " || \
       ss -tlnp 2>/dev/null | grep -q ":$port "; then
        return 0
    else
        return 1
    fi
}

wait_for_backend() {
    echo -e "${YELLOW}Esperando que el backend inicie...${NC}"
    local max_attempts=60
    local attempt=0
    
    while [ $attempt -lt $max_attempts ]; do
        if check_port 8080; then
            # Verificar que realmente responde
            if curl -s http://localhost:8080/api/v1/projects > /dev/null 2>&1; then
                echo -e "${GREEN}✓ Backend listo${NC}"
                return 0
            fi
        fi
        sleep 1
        attempt=$((attempt + 1))
        echo -n "."
    done
    
    echo ""
    echo -e "${RED}✗ Backend no respondió a tiempo${NC}"
    return 1
}

wait_for_frontend() {
    echo -e "${YELLOW}Esperando que el frontend inicie...${NC}"
    local max_attempts=30
    local attempt=0
    
    while [ $attempt -lt $max_attempts ]; do
        if check_port 3000; then
            if curl -s http://localhost:3000 > /dev/null 2>&1; then
                echo -e "${GREEN}✓ Frontend listo${NC}"
                return 0
            fi
        fi
        sleep 1
        attempt=$((attempt + 1))
        echo -n "."
    done
    
    echo ""
    echo -e "${RED}✗ Frontend no respondió a tiempo${NC}"
    return 1
}

start_backend() {
    echo -e "${YELLOW}Iniciando backend...${NC}"
    
    # Verificar si ya está corriendo
    if check_port 8080; then
        echo -e "${YELLOW}⚠ Puerto 8080 ya está en uso${NC}"
        if [ -f "$BACKEND_PID_FILE" ]; then
            BACKEND_PID=$(cat "$BACKEND_PID_FILE")
            if ps -p "$BACKEND_PID" > /dev/null 2>&1; then
                echo -e "${GREEN}✓ Backend ya está corriendo (PID: $BACKEND_PID)${NC}"
                return 0
            fi
        fi
        echo -e "${RED}✗ Puerto 8080 ocupado por otro proceso${NC}"
        return 1
    fi
    
    cd "$BACKEND_DIR"
    
    # Iniciar backend en segundo plano
    nohup mvn spring-boot:run > "$BACKEND_LOG" 2>&1 &
    BACKEND_PID=$!
    echo "$BACKEND_PID" > "$BACKEND_PID_FILE"
    
    echo -e "${GREEN}✓ Backend iniciado (PID: $BACKEND_PID)${NC}"
    echo -e "${BLUE}  Logs: $BACKEND_LOG${NC}"
    
    wait_for_backend
    return $?
}

start_frontend() {
    echo -e "${YELLOW}Iniciando frontend...${NC}"
    
    # Verificar si ya está corriendo
    if check_port 3000; then
        echo -e "${YELLOW}⚠ Puerto 3000 ya está en uso${NC}"
        if [ -f "$FRONTEND_PID_FILE" ]; then
            FRONTEND_PID=$(cat "$FRONTEND_PID_FILE")
            if ps -p "$FRONTEND_PID" > /dev/null 2>&1; then
                echo -e "${GREEN}✓ Frontend ya está corriendo (PID: $FRONTEND_PID)${NC}"
                return 0
            fi
        fi
        echo -e "${RED}✗ Puerto 3000 ocupado por otro proceso${NC}"
        return 1
    fi
    
    cd "$FRONTEND_DIR"
    
    # Verificar node_modules
    if [ ! -d "node_modules" ]; then
        echo -e "${YELLOW}Instalando dependencias de frontend...${NC}"
        npm install
    fi
    
    # Iniciar frontend en segundo plano
    nohup npm run dev > "$FRONTEND_LOG" 2>&1 &
    FRONTEND_PID=$!
    echo "$FRONTEND_PID" > "$FRONTEND_PID_FILE"
    
    echo -e "${GREEN}✓ Frontend iniciado (PID: $FRONTEND_PID)${NC}"
    echo -e "${BLUE}  Logs: $FRONTEND_LOG${NC}"
    
    wait_for_frontend
    return $?
}

show_status() {
    echo ""
    echo -e "${BLUE}========================================${NC}"
    echo -e "${BLUE}  Estado del Sistema${NC}"
    echo -e "${BLUE}========================================${NC}"
    echo ""
    
    # Backend
    if check_port 8080 && curl -s http://localhost:8080/api/v1/projects > /dev/null 2>&1; then
        echo -e "${GREEN}✓ Backend:${NC} http://localhost:8080"
        if [ -f "$BACKEND_PID_FILE" ]; then
            BACKEND_PID=$(cat "$BACKEND_PID_FILE")
            echo -e "   PID: $BACKEND_PID"
        fi
    else
        echo -e "${RED}✗ Backend: No disponible${NC}"
    fi
    
    echo ""
    
    # Frontend
    if check_port 3000 && curl -s http://localhost:3000 > /dev/null 2>&1; then
        echo -e "${GREEN}✓ Frontend:${NC} http://localhost:3000"
        if [ -f "$FRONTEND_PID_FILE" ]; then
            FRONTEND_PID=$(cat "$FRONTEND_PID_FILE")
            echo -e "   PID: $FRONTEND_PID"
        fi
    else
        echo -e "${RED}✗ Frontend: No disponible${NC}"
    fi
    
    echo ""
    echo -e "${BLUE}URLs de Acceso:${NC}"
    echo "  Frontend:    http://localhost:3000"
    echo "  Backend:    http://localhost:8080"
    echo "  Swagger UI: http://localhost:8080/swagger-ui/index.html"
    echo "  H2 Console: http://localhost:8080/h2-console"
    echo ""
    echo -e "${BLUE}Logs:${NC}"
    echo "  Backend:  tail -f $BACKEND_LOG"
    echo "  Frontend: tail -f $FRONTEND_LOG"
    echo ""
    echo -e "${BLUE}Para detener:${NC} ./start.sh --stop"
    echo ""
}

# Procesar argumentos
BUILD=false
STOP=false
RESTART=false

while [[ $# -gt 0 ]]; do
    case $1 in
        --build)
            BUILD=true
            shift
            ;;
        --stop)
            STOP=true
            shift
            ;;
        --restart)
            RESTART=true
            shift
            ;;
        --help|-h)
            echo "Uso: $0 [opciones]"
            echo ""
            echo "Opciones:"
            echo "  --build    Compila el backend antes de iniciar"
            echo "  --stop     Detiene todos los servicios"
            echo "  --restart  Detiene y reinicia todos los servicios"
            echo "  --help     Muestra esta ayuda"
            exit 0
            ;;
        *)
            echo -e "${RED}Opción desconocida: $1${NC}"
            echo "Usa --help para ver las opciones disponibles"
            exit 1
            ;;
    esac
done

# Ejecutar según opciones
if [ "$STOP" = true ]; then
    print_header
    stop_services
    exit 0
fi

if [ "$RESTART" = true ]; then
    print_header
    stop_services
    sleep 2
fi

print_header

# Verificar dependencias
check_dependencies

# Compilar backend si es necesario
if [ "$BUILD" = true ] || [ "$RESTART" = true ]; then
    echo -e "${YELLOW}Compilando backend...${NC}"
    cd "$SCRIPT_DIR"
    mvn clean package -DskipTests -q
    echo -e "${GREEN}✓ Backend compilado${NC}"
    echo ""
fi

# Iniciar servicios
BACKEND_OK=false
FRONTEND_OK=false

if start_backend; then
    BACKEND_OK=true
else
    echo -e "${RED}✗ Error al iniciar backend${NC}"
    echo -e "${YELLOW}Verifica los logs: $BACKEND_LOG${NC}"
fi

echo ""

if start_frontend; then
    FRONTEND_OK=true
else
    echo -e "${RED}✗ Error al iniciar frontend${NC}"
    echo -e "${YELLOW}Verifica los logs: $FRONTEND_LOG${NC}"
fi

# Mostrar estado final
show_status

# Resultado final
if [ "$BACKEND_OK" = true ] && [ "$FRONTEND_OK" = true ]; then
    echo -e "${GREEN}========================================${NC}"
    echo -e "${GREEN}  Sistema iniciado correctamente${NC}"
    echo -e "${GREEN}========================================${NC}"
    exit 0
else
    echo -e "${RED}========================================${NC}"
    echo -e "${RED}  Algunos servicios no iniciaron${NC}"
    echo -e "${RED}========================================${NC}"
    exit 1
fi
