# ✅ Fase 2: Detección desde Documentos de Arquitectura - Implementación Completada

## 🎯 Objetivo

Detectar y generar roadmaps automáticamente desde documentos de arquitectura como `ARCHITECTURE.md`, eliminando la necesidad de crear archivos roadmap explícitos cuando la arquitectura está documentada.

## ✅ Componentes Implementados

### Backend

1. **ArchitectureDocumentParser** (`axiom-domain-loader`)
   - Busca documentos de arquitectura en ubicaciones estándar:
     - `ARCHITECTURE.md` (raíz)
     - `docs/ARCHITECTURE.md`
     - `docs/architecture.md`
     - `.axiom/ARCHITECTURE.md`
     - `docs/architecture/ARCHITECTURE.md`
     - Cualquier archivo en `docs/` que contenga "architecture" o "arch"
   - Parsea documentos Markdown para extraer:
     - Módulos/Layers/Componentes mencionados
     - Paths de módulos
     - Descripciones de módulos
   - Infiere estructura cuando no hay secciones explícitas

2. **ArchitectureRoadmapGenerator** (`axiom-domain-loader`)
   - Genera roadmaps válidos desde información de arquitectura
   - Crea IDs únicos basados en el nombre del documento
   - Valida roadmaps generados contra schema

3. **Integración en RepositoryRoadmapDetector**
   - Fase 1: Busca roadmaps explícitos (JSON/YAML)
   - **Fase 2: Busca y genera desde documentos de arquitectura** ➕
   - Combina ambos tipos de roadmaps en la respuesta

4. **Endpoint REST actualizado**
   - `GET /api/v1/projects/repository/roadmaps` ahora incluye:
     - Roadmaps explícitos (JSON/YAML)
     - Roadmaps generados desde documentación
   - Marca roadmaps generados con `generatedFromDocs: true`

### Frontend

1. **Indicador visual**
   - Badge "📄 Desde Docs" para roadmaps generados desde documentación
   - Diferencia visual entre roadmaps explícitos y generados

## 📋 Flujo de Funcionamiento

### Detección de Documentos

1. Busca archivos `ARCHITECTURE.md` en ubicaciones estándar
2. Parsea el contenido Markdown buscando:
   - Secciones de módulos (`## Module: X`, `### X Layer`, etc.)
   - Paths explícitos (`path: src/...`)
   - Descripciones de módulos
3. Si no encuentra secciones explícitas, infiere desde:
   - Palabras clave: "domain", "application", "infrastructure", "presentation"
   - Patrones comunes de arquitectura

### Generación de Roadmap

1. Extrae información de módulos del documento
2. Genera roadmap con:
   - ID único: `{document-name}-from-docs`
   - Nombre: "Roadmap from {Document Name}"
   - Módulos con paths inferidos si no están explícitos
3. Valida contra schema antes de retornar

## 🔍 Patrones de Detección

### Secciones Explícitas

El parser busca patrones como:
- `## Module: Domain`
- `### Domain Layer`
- `## Component: Application`

### Paths

Busca paths en formato:
- `path: src/main/java/**/domain/**`
- `location: src/...`
- `directory: ...`

### Inferencia

Si no encuentra secciones explícitas, infiere módulos desde:
- Menciones de "domain" → módulo domain
- Menciones de "application" → módulo application
- Menciones de "infrastructure" → módulo infrastructure
- Menciones de "presentation"/"api"/"rest" → módulo presentation

## ✅ Ventajas

- ✅ **No requiere archivos roadmap explícitos**: Usa documentación existente
- ✅ **Inferencia inteligente**: Genera estructura incluso sin secciones explícitas
- ✅ **Validación estricta**: Solo acepta roadmaps válidos
- ✅ **Compatible con Fase 1**: Combina roadmaps explícitos y generados
- ✅ **Indicadores claros**: Marca roadmaps generados en la UI

## 📝 Ejemplo de Documento

```markdown
# Architecture

## Module: Domain
Path: `src/main/java/com/myapp/domain/**`
Description: Domain layer containing business logic

## Module: Application
Path: `src/main/java/com/myapp/application/**`
Description: Application layer for use cases

## Module: Infrastructure
Path: `src/main/java/com/myapp/infrastructure/**`
Description: Infrastructure layer

## Module: Presentation
Path: `src/main/java/com/myapp/presentation/**`
Description: Presentation layer for REST API
```

Este documento generará automáticamente un roadmap con 4 módulos.

## 🚀 Prioridad de Detección

El sistema detecta roadmaps en este orden:

1. **Roadmaps explícitos** (Fase 1) - Mayor prioridad
   - `.axiom/roadmap.json`
   - `roadmap.json`
   - etc.

2. **Roadmaps desde documentación** (Fase 2)
   - `ARCHITECTURE.md`
   - `docs/ARCHITECTURE.md`
   - etc.

Si se encuentran ambos tipos, se muestran todos en la lista.

## ✅ Testing

Para probar:

1. Crear un repositorio con `ARCHITECTURE.md` que describa módulos
2. Crear proyecto sin seleccionar roadmap
3. Ver detalles del proyecto → debería mostrar roadmap generado
4. Ejecutar validación → debería usar roadmap generado automáticamente

```bash
# Probar detección
curl "http://localhost:8080/api/v1/projects/repository/roadmaps?repositoryUrl=https://github.com/user/repo&branch=main"
```

---

**Estado**: ✅ Fase 2 Completada
**Fecha**: 2026-01-22
**Integrado con**: Fase 1
