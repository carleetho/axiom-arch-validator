/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        // Monokai-inspired palette
        neutral: {
          900: '#1a1a1a', // Very dark background
          800: '#272822', // Main background
          700: '#3e3e3a', // Surface/Hover
          600: '#75715e', // Comments/Disabled
          50: '#f8f8f2',  // Primary Text
        },
        primary: {
          DEFAULT: '#66d9ef', // Light blue
        },
        success: {
          DEFAULT: '#a6e22e', // Green
        },
        warning: {
          DEFAULT: '#fd971f', // Orange
        },
        error: {
          DEFAULT: '#f92672', // Pink/Red
        },
        info: {
          DEFAULT: '#ae81ff', // Purple
        },
        surface: {
          dark: '#3e3d32', // Code blocks/Cards
        }
      },
      fontFamily: {
        'roboto': ['Roboto', 'sans-serif'],
        'cousine': ['Cousine', 'monospace'],
      },
      spacing: {
        '4.5': '1.125rem', // 18px
        '13': '3.25rem',   // 52px
        '18': '4.5rem',    // 72px
      },
      borderRadius: {
        'lg': '0.5rem',    // 8px
        'xl': '0.75rem',   // 12px
      }
    },
  },
  plugins: [],
}
