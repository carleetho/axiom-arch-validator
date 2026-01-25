# AXIOM Web UI

Interfaz web para AXIOM Architecture Validator - BudgetPro Architectural Guardian.

## Tecnologías

- React 18
- TypeScript
- Vite
- Tailwind CSS
- React Router DOM

## Instalación

```bash
npm install
```

## Desarrollo

Para iniciar el servidor de desarrollo:

```bash
npm run dev
```

La aplicación estará disponible en `http://localhost:5173`

## Construcción

Para construir la aplicación para producción:

```bash
npm run build
```

Los archivos compilados se generarán en la carpeta `dist/`.

## Estructura del Proyecto

```
web-ui/
├── src/
│   ├── components/
│   │   └── ReadOnlyControlPanel.tsx  # Componente principal de la UI
│   ├── App.tsx                        # Componente raíz
│   ├── main.tsx                       # Punto de entrada
│   └── index.css                      # Estilos globales
├── index.html                         # HTML principal
├── package.json                       # Dependencias
├── vite.config.ts                     # Configuración de Vite
├── tsconfig.json                      # Configuración de TypeScript
└── tailwind.config.js                 # Configuración de Tailwind CSS
```

## Diseño

La UI está basada en el diseño de Figma y utiliza:
- Fuentes: Roboto (texto) y Cousine (código)
- Colores: Esquema de colores en escala de grises con acentos
- Componentes: Header, Navigation, y Workspace View
