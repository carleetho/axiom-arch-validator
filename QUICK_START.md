# ⚡ Inicio Rápido - AXIOM Validator

## 🚀 Iniciar Sistema (Un Comando)

```bash
./start.sh
```

¡Eso es todo! El script:
- ✅ Verifica dependencias
- ✅ Inicia backend (puerto 8080)
- ✅ Inicia frontend (puerto 3000)
- ✅ Espera a que ambos estén listos
- ✅ Muestra URLs y estado

## 🛑 Detener Sistema

```bash
./stop.sh
```

## 🔄 Reiniciar Sistema

```bash
./start.sh --restart
```

## 📍 URLs Después de Iniciar

- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api/v1
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **H2 Console**: http://localhost:8080/h2-console

## 📝 Ver Logs

```bash
# Backend
tail -f /tmp/axiom-backend.log

# Frontend
tail -f /tmp/axiom-frontend.log
```

## ⚙️ Opciones del Script

```bash
./start.sh --build      # Compila antes de iniciar
./start.sh --restart    # Detiene y reinicia
./start.sh --stop       # Solo detiene
./start.sh --help       # Ayuda
```

## ✅ Verificar que Funciona

```bash
# Verificar backend
curl http://localhost:8080/api/v1/projects

# Verificar frontend
curl http://localhost:3000

# O simplemente abre en el navegador
# http://localhost:3000
```

---

**¡Listo para usar!** 🎉
