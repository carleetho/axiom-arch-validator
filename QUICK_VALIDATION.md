# Validación Rápida - Guía Interactiva

Esta guía te llevará paso a paso para validar cada aspecto crítico del sistema de forma interactiva.

## 🚀 Inicio Rápido

### Verificar que todo está corriendo:
```bash
./scripts/validate-simple.sh
```

---

## ✅ VALIDACIÓN 1: Configuration-as-Code

### ¿El Configuration-as-Code funciona?

#### Paso 1: Verificar Roadmaps Disponibles

**Opción A - Usando la UI:**
1. Abre http://localhost:3000/projects
2. Haz clic en "+ Nuevo Proyecto"
3. En el campo "Roadmap", verifica que hay opciones

**Opción B - Usando la API:**
```bash
curl http://localhost:8080/api/v1/roadmaps
```

**✅ Resultado esperado:**
- Debes ver al menos un roadmap listado
- Si no hay roadmaps en BD, se cargan del filesystem

#### Paso 2: Verificar Roadmap BudgetPro

**Usando la API:**
```bash
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction
```

**✅ Resultado esperado:**
- Respuesta JSON con `id`, `name`, `version`, `modules`
- Array `modules` con al menos 4 módulos (domain, infrastructure, application, presentation)

#### Paso 3: Crear Proyecto con Roadmap BudgetPro

**Usando la UI:**
1. Ve a http://localhost:3000/projects/new
2. Completa:
   - Nombre: "BudgetPro Validation Test"
   - URL: "https://github.com/example/budgetpro"
   - Roadmap: Selecciona "budgetpro-construction"
3. Guarda

**Usando la API:**
```bash
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "BudgetPro Test",
    "repositoryUrl": "https://github.com/example/budgetpro",
    "roadmapId": "budgetpro-construction"
  }'
```

**✅ Resultado esperado:**
- Proyecto creado exitosamente
- ID de proyecto retornado
- Roadmap asignado correctamente

#### Paso 4: Verificar que el Roadmap se Usa

**Usando la UI:**
1. Ve a la vista de detalles del proyecto
2. Verifica que muestra "budgetpro-construction" como roadmap

**Usando la API:**
```bash
# Reemplaza PROJECT_ID con el ID del proyecto creado
curl http://localhost:8080/api/v1/projects/PROJECT_ID
```

**✅ Resultado esperado:**
- Campo `roadmapId` = "budgetpro-construction"

#### Paso 5: Crear Segundo Proyecto (Diferente Dominio)

**Objetivo**: Verificar que múltiples proyectos con diferentes configuraciones funcionan.

**Usando la UI:**
1. Crea otro proyecto sin roadmap (o con otro roadmap si existe)
2. Verifica que ambos proyectos coexisten

**✅ Resultado esperado:**
- Múltiples proyectos funcionan
- Cada proyecto mantiene su configuración

**📝 Documenta:**
- [ ] ¿Puedes crear proyectos con diferentes roadmaps? Sí / No
- [ ] ¿El sistema carga roadmaps del filesystem? Sí / No
- [ ] ¿Cambiar roadmap afecta validaciones? Sí / No / N/A

---

## ✅ VALIDACIÓN 2: BudgetPro Sigue Funcionando

### ¿El sistema refactorizado produce los mismos resultados?

#### Paso 1: Verificar Estructura del Roadmap BudgetPro

**Usando la API:**
```bash
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction | grep -o '"name":"[^"]*"'
```

**✅ Resultado esperado:**
- Módulos: domain, infrastructure, application, presentation
- Cada módulo tiene un path pattern

#### Paso 2: Ejecutar Validación (si tienes repositorio)

**Nota**: Esto requiere un repositorio real o puedes simular.

**Usando la API:**
```bash
# Obtener ID del proyecto (ajusta)
PROJECT_ID=1

# Ejecutar validación
curl -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d "{\"projectId\": $PROJECT_ID, \"branch\": \"main\"}"
```

**Monitorear:**
```bash
# Ver estado (ajusta VALIDATION_ID)
watch -n 2 'curl -s http://localhost:8080/api/v1/validations/1 | grep -o "\"status\":\"[^\"]*\""'
```

**✅ Resultado esperado:**
- Validación se inicia
- Estado cambia: PENDING → RUNNING → COMPLETED/FAILED
- Sin errores críticos

#### Paso 3: Verificar Resultados

**Usando la UI:**
1. Ve al proyecto
2. En "Historial de Validaciones", verifica la validación
3. Haz clic en "Ver detalles"

**Usando la API:**
```bash
# Ver resultado (ajusta VALIDATION_ID)
curl http://localhost:8080/api/v1/validations/1

# Ver violaciones
curl http://localhost:8080/api/v1/validations/1/violations

# Ver estados de módulos
curl http://localhost:8080/api/v1/validations/1/module-statuses
```

**✅ Resultado esperado:**
- Estado final: COMPLETED o FAILED
- Violaciones listadas (si las hay)
- Estados de módulos: PASSED o FAILED

#### Paso 4: Verificar Módulos

**Usando la API:**
```bash
curl http://localhost:8080/api/v1/validations/1/module-statuses
```

**✅ Resultado esperado:**
- Estados para cada módulo del roadmap
- Violaciones asignadas a módulos correctos

**📝 Documenta:**
- [ ] ¿La validación completa sin errores? Sí / No
- [ ] ¿Los módulos se analizan correctamente? Sí / No
- [ ] ¿Las violaciones se asignan a módulos? Sí / No
- [ ] ¿Hay regresiones comparado con versión original? Sí / No / N/A

---

## ✅ VALIDACIÓN 3: Sistema Standalone Operacional

### ¿Puedes validar un repositorio remoto end-to-end?

#### Paso 1: Validar Repositorio Remoto

**Usando la UI:**
1. Crea un proyecto con un repositorio GitHub real (público)
2. Ejecuta validación desde la UI o API
3. Espera a que complete

**Usando la API:**
```bash
# Crear proyecto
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
  -d '{"projectId": 1, "branch": "main"}'
```

**✅ Resultado esperado:**
- Repositorio se clona
- Código se analiza
- Resultados se persisten
- Tiempo razonable (< 5 minutos para repos pequeños)

#### Paso 2: Verificar UI Muestra Violaciones

**En el navegador:**
1. Abre http://localhost:3000
2. Ve al Dashboard
3. Verifica que se muestran validaciones
4. Haz clic en una validación
5. Verifica violaciones

**Checklist UI:**
- [ ] Dashboard carga: Sí / No
- [ ] Validaciones se muestran: Sí / No
- [ ] Visor de violaciones funciona: Sí / No
- [ ] Filtros funcionan: Sí / No
- [ ] Detalles se muestran: Sí / No
- [ ] Gráfico de dependencias funciona: Sí / No / N/A
- [ ] Sin errores en consola del navegador: Sí / No

**✅ Resultado esperado:**
- UI funciona completamente
- Datos se muestran correctamente
- Sin errores JavaScript

**📝 Documenta:**
- [ ] ¿Puede clonar repositorios remotos? Sí / No
- [ ] ¿La validación end-to-end funciona? Sí / No
- [ ] ¿La UI muestra violaciones correctamente? Sí / No

---

## ✅ VALIDACIÓN 4: Estado del Despliegue

### ¿Qué está desplegado?

#### Paso 1: Verificar Servicios Locales

**Comandos:**
```bash
# Procesos
ps aux | grep -E "(PersistenceApplication|vite)" | grep -v grep

# Puertos
netstat -tlnp 2>/dev/null | grep -E ":(3000|8080)" || \
ss -tlnp 2>/dev/null | grep -E ":(3000|8080)"
```

**✅ Resultado esperado:**
- Backend proceso activo
- Frontend proceso activo
- Puertos en uso

#### Paso 2: Verificar Endpoints

**Comandos:**
```bash
curl http://localhost:8080/api/v1/projects
curl http://localhost:8080/api/v1/roadmaps
curl http://localhost:8080/swagger-ui/index.html | head -5
```

**✅ Resultado esperado:**
- Todos responden
- JSON válido (excepto Swagger que es HTML)

#### Paso 3: Verificar Base de Datos

**En el navegador:**
1. Abre http://localhost:8080/h2-console
2. Conecta: `jdbc:h2:mem:axiomdb`, usuario `sa`, sin contraseña
3. Ejecuta: `SELECT * FROM PROJECT;`

**✅ Resultado esperado:**
- Conexión exitosa
- Tablas existen
- Datos persisten (si hay proyectos creados)

#### Paso 4: Tipo de Despliegue

**Preguntas:**
- [ ] ¿Solo desarrollo local? Sí / No
- [ ] ¿Hay ambiente de staging? Sí / No
- [ ] ¿Hay ambiente de producción? Sí / No
- [ ] ¿Es SaaS? Sí / No
- [ ] ¿Es self-hosted? Sí / No

**📝 Documenta:**
- Tipo de despliegue actual: ___________
- URLs de staging/producción: ___________

---

## 📊 Resumen de Validación

### Configuration-as-Code
**Estado**: ✅ / ❌ / ⚠️
**Notas**: 

### BudgetPro Sin Regresiones
**Estado**: ✅ / ❌ / ⚠️
**Notas**: 

### Sistema Standalone
**Estado**: ✅ / ❌ / ⚠️
**Notas**: 

### Estado del Despliegue
**Estado**: ✅ / ❌ / ⚠️
**Notas**: 

---

## 🎯 Próximos Pasos

1. 
2. 
3. 
