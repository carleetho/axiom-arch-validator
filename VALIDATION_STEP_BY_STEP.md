# Guía Paso a Paso de Validación

Esta guía te llevará paso a paso para validar cada aspecto crítico del sistema.

## 🔍 Pre-requisitos

Antes de comenzar, verifica que:
- ✅ Backend corriendo en http://localhost:8080
- ✅ Frontend corriendo en http://localhost:3000
- ✅ Navegador web abierto

---

## 📋 VALIDACIÓN 1: Configuration-as-Code (Domain-Agnostic)

### Objetivo
Verificar que el mismo engine funciona con múltiples dominios solo cambiando el roadmap.

### Paso 1.1: Verificar Roadmaps Disponibles

**En el navegador:**
1. Abre http://localhost:3000
2. Ve a "Proyectos" (o http://localhost:3000/projects)
3. Haz clic en "Nuevo Proyecto"
4. En el campo "Roadmap", deberías ver opciones disponibles

**O usando curl:**
```bash
curl http://localhost:8080/api/v1/roadmaps
```

**✅ Criterio de Éxito:**
- Debes ver al menos el roadmap "budgetpro-construction"
- El selector de roadmap muestra opciones

### Paso 1.2: Verificar Roadmap BudgetPro con Módulos

**En el navegador:**
1. Ve a http://localhost:8080/swagger-ui/index.html
2. Busca el endpoint `GET /api/v1/roadmaps/{id}`
3. Ejecuta con `id = budgetpro-construction`
4. Verifica que la respuesta incluye un array `modules`

**O usando curl:**
```bash
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction
```

**✅ Criterio de Éxito:**
- La respuesta incluye `modules` con al menos un módulo
- Cada módulo tiene `name`, `path`, y opcionalmente `description`

### Paso 1.3: Crear Proyecto con Roadmap BudgetPro

**En el navegador:**
1. Ve a http://localhost:3000/projects
2. Haz clic en "+ Nuevo Proyecto"
3. Completa el formulario:
   - **Nombre**: "BudgetPro Test"
   - **URL del Repositorio**: "https://github.com/example/budgetpro" (o un repo real)
   - **Roadmap**: Selecciona "budgetpro-construction"
4. Haz clic en "Crear Proyecto"
5. Deberías ser redirigido a la vista de detalles del proyecto

**✅ Criterio de Éxito:**
- Proyecto se crea sin errores
- En la vista de detalles, el roadmap mostrado es "budgetpro-construction"

### Paso 1.4: Verificar que el Roadmap se Asigna Correctamente

**En el navegador:**
1. En la vista de detalles del proyecto, verifica que muestra:
   - Roadmap: "budgetpro-construction"
   - URL del repositorio
   - Fecha de creación

**✅ Criterio de Éxito:**
- El proyecto muestra el roadmap correcto
- La información se guarda correctamente

### Paso 1.5: Crear Segundo Proyecto con Diferente Configuración

**En el navegador:**
1. Crea otro proyecto:
   - **Nombre**: "Otro Dominio Test"
   - **Roadmap**: Deja vacío o selecciona otro (si existe)
2. Verifica que ambos proyectos pueden coexistir

**✅ Criterio de Éxito:**
- Múltiples proyectos con diferentes configuraciones funcionan
- Cada proyecto mantiene su propia configuración

---

## 📋 VALIDACIÓN 2: BudgetPro Sigue Funcionando (Sin Regresiones)

### Objetivo
Verificar que el sistema refactorizado produce resultados correctos para BudgetPro.

### Paso 2.1: Verificar Estructura del Roadmap BudgetPro

**Usando la API:**
```bash
# Obtener roadmap completo
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction

# Verificar módulos
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction | grep -o '"name":"[^"]*"' | head -10
```

**✅ Criterio de Éxito:**
- El roadmap tiene múltiples módulos definidos
- Cada módulo tiene un `path` pattern válido

### Paso 2.2: Ejecutar Validación (si tienes un repositorio real)

**Nota**: Esto requiere un repositorio real de BudgetPro o un repositorio de prueba.

**En el navegador:**
1. Ve al proyecto "BudgetPro Test" que creaste
2. Si el repositorio es válido, puedes intentar ejecutar una validación
3. O usa la API directamente:

**Usando la API:**
```bash
# Obtener ID del proyecto (ajusta el número)
PROJECT_ID=1

# Ejecutar validación
curl -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d "{\"projectId\": $PROJECT_ID, \"branch\": \"main\"}"
```

**✅ Criterio de Éxito:**
- La validación se inicia sin errores
- El estado cambia a "RUNNING" y luego a "COMPLETED" o "FAILED"
- Se generan resultados

### Paso 2.3: Verificar Resultados de Validación

**En el navegador:**
1. Después de que la validación complete, ve a la vista de detalles del proyecto
2. En "Historial de Validaciones", deberías ver la validación
3. Haz clic en "Ver detalles" de la validación
4. Deberías ver violaciones (si las hay)

**O usando la API:**
```bash
# Obtener resultado de validación (ajusta el ID)
VALIDATION_ID=1
curl http://localhost:8080/api/v1/validations/$VALIDATION_ID

# Ver violaciones
curl http://localhost:8080/api/v1/validations/$VALIDATION_ID/violations

# Ver estados de módulos
curl http://localhost:8080/api/v1/validations/$VALIDATION_ID/module-statuses
```

**✅ Criterio de Éxito:**
- La validación tiene un estado final (COMPLETED o FAILED)
- Si hay violaciones, se muestran correctamente
- Los módulos tienen estados asignados (PASSED/FAILED)

### Paso 2.4: Verificar que los Módulos se Analizan Correctamente

**En el navegador:**
1. En la vista de violaciones, verifica que:
   - Las violaciones tienen `moduleName` asignado
   - Los módulos coinciden con los del roadmap
2. Si el gráfico de dependencias está disponible, verifica que muestra los módulos

**✅ Criterio de Éxito:**
- Violaciones están asociadas a módulos correctos
- Todos los módulos del roadmap fueron considerados

---

## 📋 VALIDACIÓN 3: Sistema Standalone Operacional

### Objetivo
Verificar que el sistema puede validar un repositorio remoto end-to-end.

### Paso 3.1: Verificar que el Sistema Puede Clonar Repositorios

**Nota**: Esto requiere un repositorio público de GitHub o configuración de credenciales.

**Usando la API:**
```bash
# Crear proyecto con repositorio real
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "GitHub Repo Test",
    "repositoryUrl": "https://github.com/spring-projects/spring-boot",
    "roadmapId": "budgetpro-construction"
  }'

# Ejecutar validación
curl -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d '{
    "projectId": 1,
    "branch": "main"
  }'
```

**Monitorear progreso:**
```bash
# Ver estado de validación (ajusta el ID)
watch -n 2 'curl -s http://localhost:8080/api/v1/validations/1'
```

**✅ Criterio de Éxito:**
- La validación se inicia
- El estado cambia de PENDING → RUNNING → COMPLETED
- No hay errores de conexión o clonado

### Paso 3.2: Verificar UI Muestra Violaciones

**En el navegador:**
1. Abre http://localhost:3000
2. Ve al Dashboard
3. Verifica que se muestran validaciones recientes
4. Haz clic en una validación
5. Deberías ver la lista de violaciones

**Verificaciones específicas:**
- [ ] Dashboard carga sin errores
- [ ] Las validaciones se muestran en la tabla
- [ ] Al hacer clic, se abre el visor de violaciones
- [ ] Los filtros funcionan (severidad, tipo, búsqueda)
- [ ] Los detalles de violación se muestran al hacer clic
- [ ] El gráfico de dependencias se muestra (si hay roadmap)

**✅ Criterio de Éxito:**
- UI funciona sin errores
- Datos se muestran correctamente
- Interacciones responden

### Paso 3.3: Verificar Funcionalidades de la UI

**Dashboard:**
- [ ] Métricas de estado se muestran
- [ ] Gráficos de salud del proyecto se renderizan
- [ ] Tabla de validaciones recientes funciona

**Visor de Violaciones:**
- [ ] Filtros por severidad funcionan
- [ ] Filtros por tipo funcionan
- [ ] Búsqueda por texto funciona
- [ ] Ordenamiento funciona
- [ ] Paginación funciona
- [ ] Detalles de violación se muestran

**Gráfico de Dependencias:**
- [ ] Se muestra cuando hay roadmap
- [ ] Zoom y pan funcionan
- [ ] Filtros por estado funcionan
- [ ] Exportación PNG/SVG funciona (si implementado)
- [ ] Layouts avanzados funcionan (si implementado)

**Gestión de Proyectos:**
- [ ] Lista de proyectos se muestra
- [ ] Búsqueda de proyectos funciona
- [ ] Crear proyecto funciona
- [ ] Editar proyecto funciona
- [ ] Eliminar proyecto funciona (con confirmación)

---

## 📋 VALIDACIÓN 4: Estado del Despliegue

### Paso 4.1: Verificar Servicios Locales

**Comandos:**
```bash
# Verificar procesos
ps aux | grep -E "(PersistenceApplication|vite)" | grep -v grep

# Verificar puertos
netstat -tlnp 2>/dev/null | grep -E ":(3000|8080)" || \
ss -tlnp 2>/dev/null | grep -E ":(3000|8080)"
```

**✅ Criterio de Éxito:**
- Backend proceso activo
- Frontend proceso activo
- Puertos 8080 y 3000 en uso

### Paso 4.2: Verificar Endpoints de API

**Comandos:**
```bash
# Proyectos
curl http://localhost:8080/api/v1/projects

# Roadmaps
curl http://localhost:8080/api/v1/roadmaps

# Swagger
curl http://localhost:8080/swagger-ui/index.html | head -5
```

**✅ Criterio de Éxito:**
- Todos los endpoints responden
- Respuestas son JSON válido (excepto Swagger que es HTML)

### Paso 4.3: Verificar Base de Datos

**En el navegador:**
1. Abre http://localhost:8080/h2-console
2. Conecta con:
   - **JDBC URL**: `jdbc:h2:mem:axiomdb`
   - **Usuario**: `sa`
   - **Contraseña**: (vacía)
3. Ejecuta: `SELECT * FROM PROJECT;`
4. Verifica que hay datos (si creaste proyectos)

**✅ Criterio de Éxito:**
- H2 Console accesible
- Puedes conectarte a la BD
- Las tablas existen (PROJECT, VALIDATION_RUN, VIOLATION, etc.)

### Paso 4.4: Verificar Documentación

**En el navegador:**
1. Abre http://localhost:8080/swagger-ui/index.html
2. Verifica que se muestran todos los endpoints:
   - Projects
   - Validations
   - Roadmaps
3. Prueba ejecutar un endpoint desde Swagger

**✅ Criterio de Éxito:**
- Swagger UI carga correctamente
- Todos los endpoints están documentados
- Puedes ejecutar endpoints desde Swagger

---

## 📊 Checklist de Validación Completa

Usa este checklist para documentar tus resultados:

### Configuration-as-Code
- [ ] Múltiples roadmaps disponibles
- [ ] Proyectos pueden usar diferentes roadmaps
- [ ] Cambiar roadmap afecta validaciones
- [ ] Roadmap BudgetPro funciona correctamente

### BudgetPro Sin Regresiones
- [ ] Roadmap BudgetPro se carga correctamente
- [ ] Módulos del roadmap se analizan
- [ ] Violaciones se asignan a módulos correctos
- [ ] Estados de módulos son correctos

### Sistema Standalone
- [ ] Puede clonar repositorios remotos
- [ ] Validación end-to-end funciona
- [ ] UI muestra violaciones correctamente
- [ ] Todos los componentes de UI funcionan

### Estado del Despliegue
- [ ] Backend corriendo localmente
- [ ] Frontend corriendo localmente
- [ ] Base de datos accesible
- [ ] Documentación API disponible
- [ ] Sin errores en logs

---

## 🐛 Troubleshooting

### Backend no responde
```bash
# Verificar logs
tail -50 /tmp/backend.log

# Reiniciar backend
pkill -f PersistenceApplication
cd axiom-persistence && mvn spring-boot:run
```

### Frontend no responde
```bash
# Verificar logs
tail -50 /tmp/frontend.log

# Reiniciar frontend
pkill -f vite
cd web-ui && npm run dev
```

### Endpoints devuelven 404
- Verifica que los controladores están en el package scan
- Verifica logs del backend para errores de registro

### Base de datos vacía
- Es normal si es H2 en memoria
- Los datos se pierden al reiniciar
- Para persistencia, configura PostgreSQL

---

## 📝 Documentar Resultados

Después de completar las validaciones, crea un archivo `VALIDATION_RESULTS.md` con:
- Fecha de validación
- Resultados de cada validación
- Problemas encontrados
- Screenshots (opcional)
- Notas adicionales
