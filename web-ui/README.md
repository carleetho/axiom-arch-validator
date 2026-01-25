# AXIOM Web UI

Comprehensive web interface for the **AXIOM Architecture Validator** (BudgetPro Architectural Guardian). This application provides a high-performance dashboard for monitoring architectural governance, audits, and real-time logs.

## Technology Stack

The project utilizes a modern, high-performance stack optimized for developer experience and production efficiency:

- **Core Framework:** [React 18.2.0](https://react.dev/)
- **Build Tool:** [Vite 5.0.8](https://vitejs.dev/)
- **Language:** [TypeScript 5.2.2](https://www.typescriptlang.org/)
- **Styling:** [Tailwind CSS 3.3.6](https://tailwindcss.com/)
- **Routing:** [React Router 6.20.0](https://reactrouter.com/)
- **Quality:** [ESLint](https://eslint.org/) & [PostCSS](https://postcss.org/)

### Framework Choice Rationale

- **React:** Selected for its component-based architecture, extensive ecosystem, and robust support for complex state management in dashboard environments.
- **Vite:** Chosen over legacy tools (like Create React App) for its near-instantaneous Hot Module Replacement (HMR) and extremely fast build times using ES modules.
- **TypeScript:** Ensures enterprise-grade type safety, minimizing runtime errors and providing superior IDE intellisense.
- **Tailwind CSS:** Enables rapid UI development with a utility-first approach while maintaining a consistent design system.

## Performance Characteristics

Based on verification audits (Jan 2026):

| Metric                 | Measured Value | Target   | Status        |
| :--------------------- | :------------- | :------- | :------------ |
| **Dev Startup (Cold)** | 330 ms         | < 5.0 s  | ✓ Optimal     |
| **Dev Startup (Warm)** | 494 ms         | < 5.0 s  | ✓ Optimal     |
| **HMR Refresh Time**   | < 1.0 s        | < 1.0 s  | ✓ Instant     |
| **Prod JS Bundle**     | 242 KB         | < 500 KB | ✓ Lightweight |
| **Full Build Time**    | 3.1 s          | N/A      | ✓ Fast        |

## Directory Structure

```text
web-ui/
├── src/
│   ├── components/     # Reusable UI components (Views, Layouts)
│   ├── hooks/          # Custom React hooks (e.g., useRepository)
│   ├── utils/          # Utility functions and helpers
│   ├── App.tsx         # Root application component
│   ├── main.tsx        # Application entry point & StrictMode config
│   └── index.css       # Global styles and Tailwind directives
├── public/             # Static assets (icons, images)
├── dist/               # Production build output (generated)
├── index.html          # HTML template
├── vite.config.ts      # Vite plugin and build configuration
├── tsconfig.json       # TypeScript compiler settings
├── tailwind.config.js  # Tailwind theme and content configuration
└── package.json        # Dependencies and scripts
```

## Setup & Development

### Prerequisites

- [Node.js](https://nodejs.org/) (Recommended: Latest LTS)
- npm (pkg manager)

### Installation

```bash
npm install
```

### Available Commands

- `npm run dev`: Starts the development server at `http://localhost:5173`.
- `npm run build`: Generates a production-ready bundle in the `dist/` folder (runs TypeScript checks first).
- `npm run preview`: Locally serves the production build for final verification.
- `npm run lint`: Executes ESLint to find and fix code quality issues.

## Design System

The UI adheres to a premium, dark-themed aesthetic:

- **Typography:** Roboto for general text, Cousine for technical/monospaced data.
- **Aesthetics:** High-contrast grayscale scheme with vibrant accent colors for status indications.
- **Interaction:** Dynamic hover states and micro-animations for enhanced feedback.
