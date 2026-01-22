#!/bin/bash

# Script para detener el sistema AXIOM Validator
# Uso: ./stop.sh

set -e

# Colores
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

BACKEND_PID_FILE="/tmp/axiom-backend.pid"
FRONTEND_PID_FILE="/tmp/axiom-frontend.pid"

echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}  Deteniendo AXIOM Validator${NC}"
echo -e "${BLUE}========================================${NC}"
echo ""

# Detener backend
if [ -f "$BACKEND_PID_FILE" ]; then
    BACKEND_PID=$(cat "$BACKEND_PID_FILE")
    if ps -p "$BACKEND_PID" > /dev/null 2>&1; then
        echo -e "${YELLOW}Deteniendo backend (PID: $BACKEND_PID)...${NC}"
        kill "$BACKEND_PID" 2>/dev/null || true
        sleep 2
        if ps -p "$BACKEND_PID" > /dev/null 2>&1; then
            kill -9 "$BACKEND_PID" 2>/dev/null || true
        fi
        echo -e "${GREEN}✓ Backend detenido${NC}"
    else
        echo -e "${YELLOW}Backend no estaba corriendo${NC}"
    fi
    rm -f "$BACKEND_PID_FILE"
else
    echo -e "${YELLOW}No se encontró archivo PID del backend${NC}"
fi

# También buscar por nombre
pkill -f "PersistenceApplication" 2>/dev/null && echo -e "${GREEN}✓ Procesos backend adicionales detenidos${NC}" || true

# Detener frontend
if [ -f "$FRONTEND_PID_FILE" ]; then
    FRONTEND_PID=$(cat "$FRONTEND_PID_FILE")
    if ps -p "$FRONTEND_PID" > /dev/null 2>&1; then
        echo -e "${YELLOW}Deteniendo frontend (PID: $FRONTEND_PID)...${NC}"
        kill "$FRONTEND_PID" 2>/dev/null || true
        sleep 1
        if ps -p "$FRONTEND_PID" > /dev/null 2>&1; then
            kill -9 "$FRONTEND_PID" 2>/dev/null || true
        fi
        echo -e "${GREEN}✓ Frontend detenido${NC}"
    else
        echo -e "${YELLOW}Frontend no estaba corriendo${NC}"
    fi
    rm -f "$FRONTEND_PID_FILE"
else
    echo -e "${YELLOW}No se encontró archivo PID del frontend${NC}"
fi

# También buscar por nombre
pkill -f "vite" 2>/dev/null && echo -e "${GREEN}✓ Procesos frontend adicionales detenidos${NC}" || true

echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}  Sistema detenido${NC}"
echo -e "${GREEN}========================================${NC}"
