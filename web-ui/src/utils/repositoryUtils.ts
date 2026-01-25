// Utilidades para obtener información del repositorio desde el sistema de archivos
// Estas funciones se ejecutarán en el backend o mediante IPC en Electron

export interface GitInfo {
  remoteOrigin: string | null;
  branch: string | null;
  commit: string | null;
  isDirty: boolean;
}

/**
 * Obtiene información del repositorio Git desde una ruta local
 */
export async function getGitInfo(path: string): Promise<GitInfo> {
  try {
    // En un entorno real, esto llamaría a una API del backend
    // Por ahora, simulamos la obtención de datos
    const response = await fetch('/api/git/info', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ path }),
    });

    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error getting git info:', error);
  }

  return {
    remoteOrigin: null,
    branch: null,
    commit: null,
    isDirty: false,
  };
}

/**
 * Detecta si un directorio es un proyecto BudgetPro
 */
export async function detectBudgetPro(path: string): Promise<{
  isBudgetPro: boolean;
  projectName: string | null;
}> {
  try {
    const response = await fetch('/api/budgetpro/detect', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ path }),
    });

    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error detecting BudgetPro:', error);
  }

  return {
    isBudgetPro: false,
    projectName: null,
  };
}

/**
 * Valida la estructura del proyecto BudgetPro
 */
export async function validateBudgetProStructure(path: string): Promise<{
  validationItems: Array<{
    name: string;
    expected: string;
    detected: string;
    isValid: boolean;
  }>;
  detectedModules: string[];
}> {
  try {
    const response = await fetch('/api/budgetpro/validate', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ path }),
    });

    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error validating structure:', error);
  }

  return {
    validationItems: [],
    detectedModules: [],
  };
}

/**
 * Formatea una fecha a string legible
 */
export function formatTimestamp(date: Date | null): string {
  if (!date) return '—';
  return date.toLocaleString('es-ES', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit',
  });
}
