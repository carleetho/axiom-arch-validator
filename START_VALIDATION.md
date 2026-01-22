# 🚀 Inicio de Validación - AXIOM Validator

## Estado Actual del Sistema

✅ **Backend**: http://localhost:8080 (Corriendo)
✅ **Frontend**: http://localhost:3000 (Corriendo)
✅ **Swagger UI**: http://localhost:8080/swagger-ui/index.html
✅ **H2 Console**: http://localhost:8080/h2-console

---

## 📋 Guías de Validación Disponibles

1. **VALIDATION_STEP_BY_STEP.md** - Guía detallada paso a paso
2. **QUICK_VALIDATION.md** - Guía rápida e interactiva
3. **VALIDATION_GUIDE.md** - Guía completa con todos los detalles
4. **VALIDATION_RESULTS_TEMPLATE.md** - Plantilla para documentar resultados

---

## 🎯 Validación Rápida (5 minutos)

### 1. Configuration-as-Code

**Abre en el navegador:**
- http://localhost:3000/projects/new

**Verifica:**
- [ ] El selector de roadmap muestra opciones
- [ ] Puedes crear un proyecto con roadmap "budgetpro-construction"
- [ ] El proyecto se guarda correctamente

**O usando curl:**
```bash
# Ver roadmap BudgetPro
curl http://localhost:8080/api/v1/roadmaps/budgetpro-construction

# Crear proyecto
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "BudgetPro Test",
    "repositoryUrl": "https://github.com/example/test",
    "roadmapId": "budgetpro-construction"
  }'
```

### 2. BudgetPro Funciona

**Abre en el navegador:**
- http://localhost:3000/projects

**Verifica:**
- [ ] Proyectos se listan correctamente
- [ ] Al hacer clic, se muestran detalles
- [ ] El roadmap asignado se muestra

### 3. UI Funciona

**Abre en el navegador:**
- http://localhost:3000

**Verifica:**
- [ ] Dashboard carga
- [ ] Navegación funciona
- [ ] Sin errores en consola (F12 → Console)

### 4. Estado del Despliegue

**Ejecuta:**
```bash
./scripts/validate-simple.sh
```

**Verifica:**
- [ ] Todos los servicios responden
- [ ] Endpoints funcionan
- [ ] Procesos activos

---

## 🔍 Validación Detallada

Para una validación completa, sigue **VALIDATION_STEP_BY_STEP.md**

---

## 📝 Documentar Resultados

Usa **VALIDATION_RESULTS_TEMPLATE.md** para documentar tus hallazgos.

---

## 🆘 Problemas Comunes

### Backend no responde
```bash
# Ver logs
tail -50 /tmp/backend.log

# Reiniciar
pkill -f PersistenceApplication
cd axiom-persistence && mvn spring-boot:run
```

### Frontend no responde
```bash
# Ver logs
tail -50 /tmp/frontend.log

# Reiniciar
pkill -f vite
cd web-ui && npm run dev
```

### Roadmap no encontrado
- El roadmap debe estar en el directorio de trabajo del backend
- O debe estar en la base de datos
- Verifica: `ls -la budgetpro-construction.json`

---

## ✅ Checklist Rápido

- [ ] Backend corriendo
- [ ] Frontend corriendo
- [ ] Puedo crear proyectos
- [ ] Roadmap BudgetPro disponible
- [ ] UI funciona correctamente
- [ ] Sin errores en logs

---

**¡Comienza con la validación rápida y luego profundiza según necesites!**
