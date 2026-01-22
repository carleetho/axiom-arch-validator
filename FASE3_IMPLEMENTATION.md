# ✅ Fase 3: Análisis de Estructura de Código - Implementación Completada

## 🎯 Objetivo

Generar roadmaps sugeridos automáticamente analizando la estructura de paquetes y directorios del código, detectando patrones arquitectónicos comunes y creando roadmaps válidos sin necesidad de archivos explícitos o documentación.

## ✅ Componentes Implementados

### Backend

1. **CodeStructureAnalyzer** (`axiom-domain-loader`)
   - Analiza estructura de paquetes/directorios
   - Detecta módulos basándose en nombres de paquetes
   - Identifica patrones arquitectónicos:
     - **DDD** (Domain-Driven Design)
     - **Clean Architecture**
     - **Hexagonal Architecture**
     - **Layered Architecture**
   - Infiere paths y descripciones de módulos

2. **SuggestedRoadmapGenerator** (`axiom-domain-loader`)
   - Genera roadmaps válidos desde análisis de estructura
   - Crea IDs únicos basados en nombre del proyecto
   - Genera nombres descriptivos según patrón detectado
   - Valida roadmaps generados contra schema

3. **Integración en RepositoryRoadmapDetector**
   - **Fase 1**: Busca roadmaps explícitos (JSON/YAML)
   - **Fase 2**: Busca y genera desde documentación
   - **Fase 3**: Genera desde análisis de código (solo si no hay roadmaps anteriores) ➕

### Frontend

1. **Badge "💡 Sugerido"**
   - Indica roadmaps generados desde análisis de código
   - Diferencia visual clara de otros tipos

## 📋 Flujo de Funcionamiento

### Análisis de Estructura

1. **Encuentra directorio fuente**
   - Busca en: `src/main/java`, `src/main/kotlin`, `src`, `app/src/main/java`

2. **Analiza paquetes**
   - Recorre estructura hasta 3 niveles de profundidad
   - Identifica nombres de módulos válidos
   - Normaliza nombres (lowercase, sin caracteres especiales)

3. **Detecta patrones**
   - Compara módulos encontrados con patrones conocidos
   - Asigna score a cada patrón
   - Selecciona patrón con mayor score

4. **Genera roadmap**
   - Crea módulos con paths inferidos
   - Agrega descripciones basadas en nombres
   - Valida contra schema

### Patrones Arquitectónicos Soportados

#### Domain-Driven Design (DDD)
- Módulos: `domain`, `entity`, `aggregate`, `repository`, `application`, `service`, `usecase`, `infrastructure`, `presentation`, `controller`, `api`

#### Clean Architecture
- Módulos: `entities`, `entity`, `domain`, `usecases`, `usecase`, `interactors`, `application`, `interfaces`, `adapters`, `presentation`, `frameworks`, `infrastructure`

#### Hexagonal Architecture
- Módulos: `domain`, `core`, `business`, `ports`, `port`, `inbound`, `outbound`, `adapters`, `adapter`, `infrastructure`, `primary`, `secondary`

#### Layered Architecture
- Módulos: `domain`, `model`, `entity`, `service`, `business`, `application`, `repository`, `dao`, `persistence`, `infrastructure`, `controller`, `web`, `api`, `presentation`, `rest`

## 🔍 Inferencia de Módulos

### Nombres Válidos

El sistema reconoce módulos que contengan:
- Palabras clave arquitectónicas (domain, application, infrastructure, etc.)
- Nombres comunes de capas
- Patrones de nombres estándar

### Paths Inferidos

Si no encuentra paths explícitos, infiere desde:
- Estructura de directorios encontrada
- Patrones comunes según tipo de módulo
- Convenciones estándar de Java/Kotlin

### Descripciones Generadas

- **Domain**: "Domain layer containing business logic and entities"
- **Application**: "Application layer for use cases and business services"
- **Infrastructure**: "Infrastructure layer for external integrations and persistence"
- **Presentation**: "Presentation layer for user interface and API"
- **Adapter/Port**: "Adapter layer for external interfaces"

## ✅ Prioridad de Detección

El sistema detecta roadmaps en este orden:

1. **Roadmaps explícitos** (Fase 1) - Mayor prioridad
   - `.axiom/roadmap.json`
   - `roadmap.json`
   - etc.

2. **Roadmaps desde documentación** (Fase 2)
   - `ARCHITECTURE.md`
   - `docs/ARCHITECTURE.md`
   - etc.

3. **Roadmaps sugeridos** (Fase 3) - Solo si no hay anteriores
   - Análisis de estructura de código
   - Detección de patrones arquitectónicos

## 🎯 Ejemplo de Funcionamiento

### Estructura de Código

```
src/main/java/com/myapp/
  ├── domain/
  │   └── ...
  ├── application/
  │   └── ...
  ├── infrastructure/
  │   └── ...
  └── presentation/
      └── ...
```

### Roadmap Generado

```json
{
  "id": "myapp-suggested",
  "version": "1.0.0",
  "name": "Suggested Layered Roadmap",
  "description": "Auto-generated roadmap from code structure analysis. Detected layered architecture pattern with 4 module(s).",
  "modules": [
    {
      "name": "Domain",
      "path": "src/main/java/**/domain/**",
      "description": "Domain layer containing business logic and entities"
    },
    {
      "name": "Application",
      "path": "src/main/java/**/application/**",
      "description": "Application layer for use cases and business services"
    },
    {
      "name": "Infrastructure",
      "path": "src/main/java/**/infrastructure/**",
      "description": "Infrastructure layer for external integrations and persistence"
    },
    {
      "name": "Presentation",
      "path": "src/main/java/**/presentation/**",
      "description": "Presentation layer for user interface and API"
    }
  ]
}
```

## ✅ Ventajas

- ✅ **Funciona sin configuración**: No requiere archivos ni documentación
- ✅ **Detección inteligente**: Reconoce patrones arquitectónicos comunes
- ✅ **Inferencia robusta**: Genera paths y descripciones automáticamente
- ✅ **Validación estricta**: Solo acepta roadmaps válidos
- ✅ **Último recurso**: Solo se usa si no hay roadmaps explícitos o documentación

## ⚠️ Limitaciones

- ⚠️ **Requiere estructura clara**: Funciona mejor con proyectos bien organizados
- ⚠️ **Puede inferir incorrectamente**: En proyectos con estructura no estándar
- ⚠️ **Solo Java/Kotlin**: Optimizado para proyectos JVM
- ⚠️ **Paths inferidos**: Pueden no ser 100% precisos

## 🚀 Uso Recomendado

La Fase 3 es útil cuando:
- No hay roadmap explícito en el repositorio
- No hay documentación de arquitectura
- El proyecto sigue patrones arquitectónicos estándar
- Se quiere una validación rápida sin configuración

**Recomendación**: Usar Fase 3 como último recurso. Es mejor tener roadmaps explícitos o documentación.

## ✅ Testing

Para probar:

1. Crear repositorio con estructura de paquetes clara (domain, application, etc.)
2. No crear roadmap explícito ni ARCHITECTURE.md
3. Crear proyecto sin seleccionar roadmap
4. Ver detalles del proyecto → debería mostrar roadmap sugerido
5. Ejecutar validación → debería usar roadmap sugerido automáticamente

```bash
# Probar detección
curl "http://localhost:8080/api/v1/projects/repository/roadmaps?repositoryUrl=https://github.com/user/repo&branch=main"
```

---

**Estado**: ✅ Fase 3 Completada
**Fecha**: 2026-01-22
**Integrado con**: Fase 1 y Fase 2

## 📊 Resumen de las 3 Fases

### Fase 1: Roadmaps Explícitos ✅
- Busca archivos JSON/YAML de roadmap
- Mayor prioridad
- Más confiable

### Fase 2: Desde Documentación ✅
- Parsea ARCHITECTURE.md
- Genera roadmap desde documentación
- Prioridad media

### Fase 3: Análisis de Código ✅
- Analiza estructura de paquetes
- Detecta patrones arquitectónicos
- Genera roadmap sugerido
- Último recurso

**El sistema ahora puede detectar roadmaps de 3 formas diferentes, en orden de prioridad!** 🎉
