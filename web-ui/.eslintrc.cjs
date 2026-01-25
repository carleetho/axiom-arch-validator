module.exports = {
  root: true,
  env: { browser: true, es2020: true },
  extends: [
    'eslint:recommended',
    'plugin:@typescript-eslint/recommended',
    'plugin:react-hooks/recommended',
  ],
  ignorePatterns: ['dist', '.eslintrc.cjs'],
  parser: '@typescript-eslint/parser',
  plugins: ['react-refresh'],
  rules: {
    'react-refresh/only-export-components': [
      'warn',
      { allowConstantExport: true },
    ],
  },
  overrides: [
    {
      files: ['src/components/**/*'],
      rules: {
        'no-restricted-imports': [
          'error',
          {
            patterns: [
              {
                group: ['@services/*', '*/services/*'],
                message: 'Pure UI components should not access services directly. Use props or custom hooks.',
              },
              {
                group: ['@views/*', '*/views/*'],
                message: 'Components cannot import views. This creates circular dependencies.',
              },
            ],
          },
        ],
      },
    },
  ],
}
