# 🚀 Inicio Rápido del Sistema

## Scripts Disponibles

### `start.sh` - Iniciar Sistema Completo

Inicia automáticamente backend y frontend.

**Uso básico:**
```bash
./start.sh
```

**Opciones:**
```bash
./start.sh --build      # Compila el backend antes de iniciar
./start.sh --restart    # Detiene y reinicia todo
./start.sh --stop       # Solo detiene los servicios
./start.sh --help       # Muestra ayuda
```

**Ejemplos:**
```bash
# Iniciar sistema (usa compilación existente)
./start.sh

# Compilar e iniciar
./start.sh --build

# Reiniciar todo
./start.sh --restart
```

### `stop.sh` - Detener Sistema

Detiene todos los servicios del sistema.

**Uso:**
```bash
./stop.sh
```

## 📋 Requisitos Previos

El script verifica automáticamente:
- ✅ Java 17 o superior
- ✅ Maven
- ✅ Node.js
- ✅ npm

Si falta algo, el script te indicará qué instalar.

## 🔄 Flujo de Inicio

1. **Verifica dependencias** - Java, Maven, Node.js, npm
2. **Detiene servicios existentes** (si están corriendo)
3. **Compila backend** (si usas `--build`)
4. **Inicia backend** - Spring Boot en puerto 8080
5. **Espera backend** - Verifica que responda
6. **Instala dependencias frontend** (si es necesario)
7. **Inicia frontend** - Vite en puerto 3000
8. **Espera frontend** - Verifica que responda
9. **Muestra estado** - URLs y información

## 📊 Verificar Estado

Después de iniciar, el script muestra:

```
========================================
  Estado del Sistema
========================================

✓ Backend: http://localhost:8080
   PID: 12345

✓ Frontend: http://localhost:3000
   PID: 12346

URLs de Acceso:
  Frontend:    http://localhost:3000
  Backend:    http://localhost:8080
  Swagger UI: http://localhost:8080/swagger-ui/index.html
  H2 Console: http://localhost:8080/h2-console

Logs:
  Backend:  tail -f /tmp/axiom-backend.log
  Frontend: tail -f /tmp/axiom-frontend.log
```

## 📝 Logs

Los logs se guardan en:
- **Backend**: `/tmp/axiom-backend.log`
- **Frontend**: `/tmp/axiom-frontend.log`

Ver logs en tiempo real:
```bash
# Backend
tail -f /tmp/axiom-backend.log

# Frontend
tail -f /tmp/axiom-frontend.log

# Ambos
tail -f /tmp/axiom-*.log
```

## 🐛 Troubleshooting

### Puerto ya en uso

Si el puerto 8080 o 3000 está ocupado:
```bash
# Ver qué proceso usa el puerto
lsof -i :8080
lsof -i :3000

# O detener todo y reiniciar
./stop.sh
./start.sh
```

### Backend no inicia

1. Verifica logs: `tail -f /tmp/axiom-backend.log`
2. Verifica que Java 17+ esté instalado: `java -version`
3. Verifica que Maven funcione: `mvn --version`
4. Intenta compilar manualmente: `cd axiom-persistence && mvn clean package`

### Frontend no inicia

1. Verifica logs: `tail -f /tmp/axiom-frontend.log`
2. Verifica que Node.js esté instalado: `node --version`
3. Instala dependencias: `cd web-ui && npm install`
4. Intenta iniciar manualmente: `cd web-ui && npm run dev`

### Servicios no responden

```bash
# Verificar procesos
ps aux | grep -E "(PersistenceApplication|vite)"

# Verificar puertos
netstat -tlnp | grep -E ":(3000|8080)"
# o
ss -tlnp | grep -E ":(3000|8080)"

# Probar endpoints
curl http://localhost:8080/api/v1/projects
curl http://localhost:3000
```

## 🔄 Reinicio Rápido

```bash
# Detener y reiniciar
./start.sh --restart

# O manualmente
./stop.sh
./start.sh
```

## ⚙️ Configuración Avanzada

### Cambiar puertos

**Backend** (puerto 8080):
Edita `axiom-persistence/src/main/resources/application.yml`:
```yaml
server:
  port: 8080
```

**Frontend** (puerto 3000):
Edita `web-ui/vite.config.ts`:
```typescript
server: {
  port: 3000,
  ...
}
```

### Variables de entorno

El script usa valores por defecto. Para personalizar:

```bash
# Backend log
export AXIOM_BACKEND_LOG="/ruta/personalizada/backend.log"

# Frontend log
export AXIOM_FRONTEND_LOG="/ruta/personalizada/frontend.log"
```

## 📚 Comandos Útiles

```bash
# Iniciar sistema
./start.sh

# Reiniciar con compilación
./start.sh --build --restart

# Detener sistema
./stop.sh

# Ver estado
./start.sh --stop  # Muestra estado antes de detener

# Ver logs
tail -f /tmp/axiom-backend.log
tail -f /tmp/axiom-frontend.log

# Verificar servicios
curl http://localhost:8080/api/v1/projects
curl http://localhost:3000
```

## ✅ Checklist de Inicio

- [ ] Dependencias instaladas (Java, Maven, Node.js)
- [ ] Scripts tienen permisos de ejecución (`chmod +x start.sh stop.sh`)
- [ ] Puertos 8080 y 3000 disponibles
- [ ] Ejecutar `./start.sh`
- [ ] Verificar que ambos servicios responden
- [ ] Abrir http://localhost:3000 en el navegador

---

**¡Listo!** El sistema debería estar corriendo y listo para usar.
