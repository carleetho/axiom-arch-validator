# 🔍 Análisis: Detección Automática de Roadmaps

## ✅ Compatibilidad con Arquitectura Actual

### Principios que NO se Violan

1. **Domain-Agnostic Validation** ✅
   - Los roadmaps son configuración externa, no lógica hardcodeada
   - La detección automática mantiene este principio
   - El motor de validación sigue siendo independiente del dominio

2. **Configuration-as-Code** ✅
   - Los roadmaps ya son archivos de configuración
   - Buscarlos en el repositorio es una extensión natural
   - Compatible con el principio de "configuración como código"

3. **RoadmapProvider Pattern** ✅
   - La interfaz `RoadmapProvider` permite múltiples implementaciones
   - Podemos crear `RepositoryRoadmapProvider` sin romper código existente
   - El sistema ya soporta múltiples fuentes (filesystem, database)

4. **Separación de Responsabilidades** ✅
   - El análisis del código ya existe (`CodeAnalyzer`)
   - La detección de roadmaps sería una nueva responsabilidad
   - No mezcla responsabilidades existentes

## 🎯 Propuesta de Implementación

### Estrategia de Detección (Orden de Prioridad)

1. **Roadmaps en el Repositorio** (Alta Prioridad)
   - Buscar archivos roadmap en ubicaciones estándar:
     - `.axiom/roadmap.json`
     - `axiom-roadmap.json`
     - `docs/roadmap.json`
     - `roadmap.json` (raíz)
   - Buscar múltiples roadmaps si existen

2. **Documentos Canónicos** (Media Prioridad)
   - Buscar documentos que definan arquitectura:
     - `ARCHITECTURE.md`
     - `docs/ARCHITECTURE.md`
     - `docs/architecture/*.md`
   - Extraer estructura de módulos de estos documentos

3. **Análisis de Estructura de Código** (Baja Prioridad)
   - Analizar estructura de paquetes/directorios
   - Inferir módulos basándose en convenciones:
     - DDD: `domain`, `application`, `infrastructure`
     - Clean Architecture: `entities`, `use-cases`, `interfaces`
     - Hexagonal: `domain`, `ports`, `adapters`
   - Generar roadmap sugerido automáticamente

4. **Selección Manual** (Fallback)
   - Si no se encuentra nada, permitir selección manual
   - Mostrar roadmaps disponibles del sistema

### Arquitectura Propuesta

```
RepositoryRoadmapDetector
├── detectRoadmapsInRepository(Path workspace)
│   ├── Buscar archivos roadmap estándar
│   ├── Buscar documentos de arquitectura
│   └── Retornar lista de roadmaps encontrados
│
├── analyzeCodeStructure(Path workspace)
│   ├── Analizar estructura de paquetes
│   ├── Detectar patrones arquitectónicos
│   └── Generar roadmap sugerido
│
└── extractFromArchitectureDocs(Path workspace)
    ├── Buscar ARCHITECTURE.md
    ├── Parsear estructura de módulos
    └── Generar roadmap desde documentación
```

### Nuevos Componentes

1. **RepositoryRoadmapProvider**
   - Implementa `RoadmapProvider`
   - Carga roadmaps desde el workspace del repositorio
   - Compatible con `FileSystemRoadmapProvider` existente

2. **RoadmapDetector**
   - Servicio para detectar roadmaps en repositorios
   - Múltiples estrategias de detección
   - Retorna lista de roadmaps candidatos

3. **CodeStructureAnalyzer**
   - Analiza estructura de código
   - Detecta patrones arquitectónicos comunes
   - Genera roadmaps sugeridos

## 📋 Flujo Propuesto

### Al Ejecutar Validación

1. **Clonar Repositorio** (ya existe)
2. **Detectar Roadmaps** (nuevo)
   - Buscar archivos roadmap
   - Buscar documentos de arquitectura
   - Analizar estructura de código
3. **Selección Automática/Manual**
   - Si se encuentra 1 roadmap: usar automáticamente
   - Si se encuentran múltiples: mostrar selector
   - Si no se encuentra: mostrar selector con opciones del sistema
4. **Validar** (ya existe)

### En el Frontend

1. Al crear proyecto: campo roadmap es opcional
2. Al ejecutar validación:
   - Si no hay roadmap: detectar automáticamente
   - Mostrar roadmap detectado para confirmación
   - Permitir cambiar si es necesario
3. Guardar roadmap detectado en el proyecto para futuras validaciones

## ⚠️ Consideraciones

### Ventajas

- ✅ Mejora UX significativamente
- ✅ Reduce fricción para nuevos usuarios
- ✅ Compatible con Configuration-as-Code
- ✅ No rompe funcionalidad existente
- ✅ Permite roadmaps versionados con el código

### Desafíos

- ⚠️ Detección puede ser lenta (requiere análisis)
- ⚠️ Falsos positivos en detección automática
- ⚠️ Necesita estrategias de caché
- ⚠️ Requiere validación de roadmaps detectados

### Soluciones

1. **Caché de Detección**
   - Guardar roadmap detectado en el proyecto
   - Solo re-detectar si el repositorio cambia

2. **Confirmación del Usuario**
   - Siempre mostrar roadmap detectado
   - Permitir cambiar antes de validar

3. **Validación Estricta**
   - Validar roadmaps detectados contra schema
   - Rechazar roadmaps inválidos

## 🔄 Compatibilidad con Sistema Actual

### No Rompe Nada

- ✅ Roadmaps del sistema siguen funcionando
- ✅ Selección manual sigue disponible
- ✅ Roadmaps en BD siguen funcionando
- ✅ FileSystemRoadmapProvider sigue funcionando

### Extiende Funcionalidad

- ➕ Nuevo: Detección automática
- ➕ Nuevo: Roadmaps en repositorio
- ➕ Nuevo: Análisis de estructura
- ➕ Nuevo: Generación automática de roadmaps

## ✅ Conclusión

**La propuesta es COMPATIBLE y BENEFICIOSA:**

1. ✅ No viola principios arquitectónicos
2. ✅ Extiende funcionalidad sin romper código
3. ✅ Mejora significativamente la UX
4. ✅ Alinea con Configuration-as-Code
5. ✅ Permite roadmaps versionados con código

**Recomendación: IMPLEMENTAR con enfoque incremental**
