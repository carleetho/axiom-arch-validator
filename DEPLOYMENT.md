# Guía de Despliegue - AXIOM Validator

## Estado del Despliegue

✅ **Backend (Spring Boot)**: Corriendo en http://localhost:8080
✅ **Frontend (React/Vite)**: Corriendo en http://localhost:3000

## URLs de Acceso

### Frontend
- **Aplicación Web**: http://localhost:3000
- **Dashboard**: http://localhost:3000/
- **Proyectos**: http://localhost:3000/projects
- **Validaciones**: http://localhost:3000/validations

### Backend API
- **API Base**: http://localhost:8080/api/v1
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs
- **H2 Console**: http://localhost:8080/h2-console

### Endpoints Principales

#### Proyectos
- `GET /api/v1/projects` - Listar proyectos
- `POST /api/v1/projects` - Crear proyecto
- `GET /api/v1/projects/{id}` - Obtener proyecto
- `PUT /api/v1/projects/{id}` - Actualizar proyecto
- `DELETE /api/v1/projects/{id}` - Eliminar proyecto
- `GET /api/v1/projects/{id}/validations` - Validaciones del proyecto

#### Validaciones
- `POST /api/v1/validations` - Iniciar validación
- `GET /api/v1/validations/{id}` - Obtener resultado de validación
- `GET /api/v1/validations/{id}/violations` - Obtener violaciones
- `GET /api/v1/validations/{id}/module-statuses` - Obtener estados de módulos

#### Roadmaps
- `GET /api/v1/roadmaps` - Listar roadmaps
- `GET /api/v1/roadmaps/{id}` - Obtener roadmap con módulos

## Comandos para Iniciar

### Backend (Spring Boot)
```bash
cd axiom-persistence
mvn spring-boot:run
```

### Frontend (Vite)
```bash
cd web-ui
npm run dev
```

## Comandos para Detener

### Detener Backend
```bash
pkill -f PersistenceApplication
```

### Detener Frontend
```bash
pkill -f vite
```

## Verificar Estado

### Verificar Backend
```bash
curl http://localhost:8080/api/v1/projects
```

### Verificar Frontend
```bash
curl http://localhost:3000
```

## Base de Datos

- **Tipo**: H2 (en memoria)
- **URL JDBC**: `jdbc:h2:mem:axiomdb`
- **Usuario**: `sa`
- **Contraseña**: (vacía)
- **Console**: http://localhost:8080/h2-console

## Notas

- El backend usa H2 en memoria, por lo que los datos se pierden al reiniciar
- El frontend tiene proxy configurado para `/api` que redirige a `http://localhost:8080`
- Los logs del backend están en `/tmp/backend.log`
- Los logs del frontend están en `/tmp/frontend.log`
