# Guía de Conexión con Repositorios GitHub

## 🔍 Problema Identificado

Cuando agregas una URL de repositorio GitHub a un proyecto, solo se guarda como referencia. **La conexión real solo ocurre cuando ejecutas una validación**.

## ✅ Solución Implementada

Se agregó un botón **"Ejecutar Validación"** en la vista de detalles del proyecto que:
1. Clona el repositorio de GitHub
2. Analiza el código
3. Genera un reporte de violaciones

## 📋 Cómo Usar

### Paso 1: Crear Proyecto con Repositorio

1. Ve a http://localhost:3000/projects
2. Haz clic en "+ Nuevo Proyecto"
3. Completa:
   - **Nombre**: Tu proyecto
   - **URL del Repositorio**: `https://github.com/usuario/repositorio`
   - **Roadmap**: Selecciona uno (opcional)
4. Guarda el proyecto

### Paso 2: Ejecutar Validación (Conexión Real)

1. Ve a la vista de detalles del proyecto
2. Verás una sección **"Ejecutar Validación"**
3. Especifica la **rama** (por defecto: "main")
4. Haz clic en **"▶ Ejecutar Validación"**

### Paso 3: Monitorear Progreso

Durante la ejecución verás:
- ⏳ Indicador de carga
- Mensaje: "Clonando repositorio y analizando código..."
- El botón muestra "Ejecutando..."

Al completar:
- Se redirige automáticamente al visor de violaciones
- O puedes ver el resultado en el historial de validaciones

## 🔧 Qué Hace el Sistema

Cuando ejecutas una validación:

1. **Clona el Repositorio**
   - Usa JGit para clonar desde GitHub
   - Crea un workspace temporal
   - Checkout de la rama especificada

2. **Analiza el Código**
   - Escanea archivos Java
   - Identifica entidades, servicios, módulos
   - Mapea dependencias

3. **Valida contra Roadmap**
   - Compara estructura con módulos del roadmap
   - Detecta violaciones de arquitectura
   - Asigna violaciones a módulos

4. **Persiste Resultados**
   - Guarda validación en BD
   - Guarda violaciones encontradas
   - Guarda estados de módulos

5. **Limpia Workspace**
   - Elimina el repositorio clonado temporalmente
   - Libera espacio en disco

## ⚠️ Requisitos

### Repositorios Públicos
- ✅ Funcionan automáticamente
- No requieren autenticación

### Repositorios Privados
- Requieren configuración de credenciales
- Ver sección "Configuración de Autenticación"

## 🔐 Configuración de Autenticación (Repositorios Privados)

Para repositorios privados, necesitas configurar credenciales:

### Opción 1: Token de GitHub

1. Genera un Personal Access Token en GitHub:
   - Settings → Developer settings → Personal access tokens
   - Permisos: `repo` (acceso completo a repositorios)

2. Configura en el backend (futuro):
   - Variables de entorno o configuración
   - El sistema usará el token automáticamente

### Opción 2: SSH (Futuro)
- Configurar claves SSH
- Usar URLs SSH en lugar de HTTPS

## 🐛 Troubleshooting

### Error: "Failed to fetch repository"

**Causas posibles:**
1. URL incorrecta
2. Repositorio privado sin autenticación
3. Repositorio no existe
4. Problemas de red

**Solución:**
- Verifica que la URL sea correcta
- Para repos privados, configura autenticación
- Verifica conectividad de red

### Error: "Failed to checkout branch"

**Causas posibles:**
1. Rama no existe
2. Nombre de rama incorrecto

**Solución:**
- Verifica que la rama existe en el repositorio
- Usa nombres exactos (case-sensitive)

### Validación Tarda Mucho

**Normal si:**
- Repositorio grande (>100MB)
- Muchos archivos Java
- Análisis complejo

**Optimizaciones futuras:**
- Clonado shallow (solo última commit)
- Análisis incremental
- Caché de resultados

## 📊 Verificar Conexión

### Usando la UI
1. Ejecuta una validación
2. Verifica que aparece en el historial
3. Si hay errores, se muestran en la UI

### Usando la API
```bash
# Ejecutar validación
curl -X POST http://localhost:8080/api/v1/validations \
  -H "Content-Type: application/json" \
  -d '{
    "projectId": 1,
    "branch": "main"
  }'

# Ver estado
curl http://localhost:8080/api/v1/validations/1
```

### Ver Logs del Backend
```bash
# Ver logs en tiempo real
tail -f /tmp/backend.log | grep -E "(Repository|clone|Git|fetch)"
```

## ✅ Checklist de Validación de Conexión

- [ ] Proyecto creado con URL de repositorio
- [ ] Botón "Ejecutar Validación" visible
- [ ] Validación se inicia al hacer clic
- [ ] Estado cambia a "RUNNING"
- [ ] Validación completa (COMPLETED o FAILED)
- [ ] Violaciones se muestran (si las hay)
- [ ] Sin errores en logs del backend

## 🎯 Próximos Pasos

1. **Ejecuta una validación** desde la UI
2. **Monitorea el progreso** en la vista de detalles
3. **Revisa los resultados** en el visor de violaciones
4. **Verifica los logs** si hay problemas

---

**Nota**: La conexión al repositorio es **temporal**. El sistema clona, analiza y luego elimina el repositorio local. Los resultados se guardan en la base de datos.
