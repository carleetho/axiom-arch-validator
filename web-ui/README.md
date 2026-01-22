# AXIOM Web UI

Interfaz web para AXIOM Architecture Validator.

## Desarrollo

```bash
# Instalar dependencias
npm install

# Iniciar servidor de desarrollo
npm run dev

# Compilar para producción
npm run build

# Vista previa de producción
npm run preview
```

## Configuración

La aplicación se conecta a la API REST en `http://localhost:8080` por defecto. 
Puedes configurar una URL diferente usando la variable de entorno `VITE_API_BASE_URL`.

## Características

- Dashboard con resumen de validaciones
- Tabla de validaciones recientes con paginación
- Métricas de salud del proyecto con gráficos
- Diseño responsive (desktop, tablet, mobile)
- Actualización automática cada 30 segundos
