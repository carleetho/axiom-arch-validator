export const MOCK_REPO_INFO = {
  rootPath: '/home/user/projects/axiom-arch-validator',
  remoteOrigin: 'https://github.com/carleetho/axiom-arch-validator',
  branch: 'main',
  commit: '748c82d',
  dirtyState: 'CLEAN',
  lastSyncTimestamp: new Date().toISOString(),
  detectedProject: 'Axiom Validator',
  isConnected: true,
};

export const MOCK_VALIDATION_ITEMS = [
  { name: 'Project Structure', expected: 'Standard', detected: 'Standard', isValid: true },
  { name: 'Configuration File', expected: 'Present', detected: 'Present', isValid: true },
  { name: 'Source Directory', expected: 'src/', detected: 'src/', isValid: true },
  { name: 'Build Output', expected: 'dist/', detected: 'missing', isValid: false },
];

export const MOCK_DETECTED_MODULES = [
  { name: 'Core Module' },
  { name: 'UI Module' },
  { name: 'API Client' },
];

export async function mockDelay(ms = 500) {
  return new Promise((resolve) => setTimeout(resolve, ms));
}
