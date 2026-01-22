# Guía de Validación - AXIOM Validator

Esta guía te ayudará a validar cada etapa crítica del sistema.

## 📋 Checklist de Validación

### 1. Configuration-as-Code (Domain-Agnostic)

#### ✅ Validación 1.1: Múltiples Dominios
**Objetivo**: Verificar que el mismo engine funciona con diferentes dominios solo cambiando el roadmap.

**Pasos**:
1. Verificar que existen roadmaps para diferentes dominios
2. Crear proyectos con diferentes roadmaps
3. Validar que cada proyecto usa su roadmap correcto

**Comandos**:
```bash
# Listar roadmaps disponibles
curl http://localhost:8080/api/v1/roadmaps

# Verificar roadmap BudgetPro
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction

# Crear proyecto con roadmap BudgetPro
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "BudgetPro Test",
    "repositoryUrl": "https://github.com/example/budgetpro",
    "roadmapId": "budgetpro-construction"
  }'
```

**Criterios de Éxito**:
- ✅ Múltiples roadmaps disponibles
- ✅ Proyectos pueden usar diferentes roadmaps
- ✅ Validaciones usan el roadmap correcto

#### ✅ Validación 1.2: Cambio de Dominio
**Objetivo**: Verificar que cambiar el roadmap de un proyecto cambia el comportamiento de validación.

**Pasos**:
1. Crear proyecto con roadmap A
2. Ejecutar validación
3. Cambiar roadmap a B
4. Ejecutar validación nuevamente
5. Comparar resultados

**Comandos**:
```bash
# Crear proyecto
PROJECT_ID=$(curl -s -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Multi-Domain",
    "repositoryUrl": "https://github.com/example/repo",
    "roadmapId": "budgetpro-construction"
  }' | jq -r '.id')

# Validar con roadmap A
curl -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d "{\"projectId\": $PROJECT_ID, \"branch\": \"main\"}"

# Cambiar roadmap
curl -X PUT http://localhost:8080/api/v1/projects/$PROJECT_ID \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Multi-Domain",
    "repositoryUrl": "https://github.com/example/repo",
    "roadmapId": "otro-roadmap"
  }'
```

**Criterios de Éxito**:
- ✅ Cambio de roadmap se refleja inmediatamente
- ✅ Validaciones usan el nuevo roadmap
- ✅ Resultados difieren según el roadmap

---

### 2. BudgetPro sigue funcionando (Sin Regresiones)

#### ✅ Validación 2.1: Comparación de Resultados
**Objetivo**: Verificar que el sistema refactorizado produce los mismos resultados que el original.

**Pasos**:
1. Identificar un repositorio BudgetPro de referencia
2. Ejecutar validación con el sistema actual
3. Comparar resultados con resultados conocidos (si existen)
4. Verificar que las reglas se aplican correctamente

**Comandos**:
```bash
# Crear proyecto BudgetPro
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "BudgetPro Validation",
    "repositoryUrl": "https://github.com/tu-org/budgetpro",
    "roadmapId": "budgetpro-construction"
  }'

# Ejecutar validación
VALIDATION_ID=$(curl -s -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d '{
    "projectId": 1,
    "branch": "main"
  }' | jq -r '.validationId')

# Ver resultados
curl http://localhost:8080/api/v1/validations/$VALIDATION_ID
```

**Criterios de Éxito**:
- ✅ Validación completa sin errores
- ✅ Violaciones detectadas correctamente
- ✅ Módulos analizados según roadmap BudgetPro
- ✅ Estados de módulos correctos

#### ✅ Validación 2.2: Reglas de Validación
**Objetivo**: Verificar que todas las reglas del roadmap BudgetPro se aplican.

**Pasos**:
1. Obtener roadmap BudgetPro
2. Verificar módulos definidos
3. Ejecutar validación
4. Verificar que todos los módulos fueron analizados

**Comandos**:
```bash
# Obtener roadmap con módulos
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction | jq '.modules'

# Verificar estados de módulos después de validación
curl http://localhost:8080/api/v1/validations/$VALIDATION_ID/module-statuses
```

**Criterios de Éxito**:
- ✅ Todos los módulos del roadmap son analizados
- ✅ Violaciones se asignan a módulos correctos
- ✅ Estados de módulos reflejan violaciones

---

### 3. Sistema Standalone Operacional

#### ✅ Validación 3.1: Validación End-to-End de Repositorio Remoto
**Objetivo**: Verificar que el sistema puede validar un repositorio remoto de GitHub completo.

**Pasos**:
1. Crear proyecto con repositorio GitHub real
2. Ejecutar validación
3. Verificar que se clona el repositorio
4. Verificar que se analiza el código
5. Verificar que se persisten los resultados

**Comandos**:
```bash
# Crear proyecto con repositorio real
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "GitHub Repo Test",
    "repositoryUrl": "https://github.com/spring-projects/spring-boot",
    "roadmapId": "budgetpro-construction"
  }'

# Ejecutar validación (esto puede tardar)
curl -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d '{
    "projectId": 1,
    "branch": "main"
  }'

# Monitorear estado
watch -n 2 'curl -s http://localhost:8080/api/v1/validations/1 | jq ".status"'
```

**Criterios de Éxito**:
- ✅ Repositorio se clona correctamente
- ✅ Código se analiza sin errores
- ✅ Resultados se persisten en BD
- ✅ Validación completa en tiempo razonable

#### ✅ Validación 3.2: UI Muestra Violaciones Correctamente
**Objetivo**: Verificar que la interfaz web muestra las violaciones de forma correcta.

**Pasos**:
1. Abrir navegador en http://localhost:3000
2. Navegar a Dashboard
3. Verificar que se muestran validaciones
4. Abrir visor de violaciones
5. Verificar filtros y detalles

**Verificaciones Manuales**:
- [ ] Dashboard carga correctamente
- [ ] Lista de validaciones se muestra
- [ ] Al hacer clic en validación, se muestran violaciones
- [ ] Filtros funcionan (severidad, tipo, búsqueda)
- [ ] Detalles de violación se muestran correctamente
- [ ] Gráfico de dependencias se muestra (si hay roadmap)

**Criterios de Éxito**:
- ✅ UI carga sin errores
- ✅ Datos se muestran correctamente
- ✅ Interacciones funcionan
- ✅ Sin errores en consola del navegador

---

### 4. Estado del Despliegue

#### ✅ Validación 4.1: Ambiente Local
**Objetivo**: Verificar qué está desplegado localmente.

**Verificaciones**:
```bash
# Verificar servicios corriendo
ps aux | grep -E "(PersistenceApplication|vite)" | grep -v grep

# Verificar puertos
netstat -tlnp 2>/dev/null | grep -E ":(3000|8080)" || \
ss -tlnp 2>/dev/null | grep -E ":(3000|8080)"

# Verificar endpoints
curl http://localhost:8080/api/v1/projects
curl http://localhost:3000
```

**Criterios de Éxito**:
- ✅ Backend corriendo en puerto 8080
- ✅ Frontend corriendo en puerto 3000
- ✅ Endpoints responden correctamente

#### ✅ Validación 4.2: Configuración de Base de Datos
**Objetivo**: Verificar configuración de persistencia.

**Verificaciones**:
```bash
# Verificar H2 Console
curl http://localhost:8080/h2-console

# Verificar que hay datos (si existen)
curl http://localhost:8080/api/v1/projects | jq '.totalElements'
```

**Criterios de Éxito**:
- ✅ Base de datos accesible
- ✅ Migraciones aplicadas
- ✅ Datos persisten correctamente

---

## 🧪 Scripts de Validación Automatizada

Ver `scripts/validate.sh` para validación automatizada.

## 📊 Reporte de Validación

Después de completar todas las validaciones, documenta los resultados en `VALIDATION_RESULTS.md`.
