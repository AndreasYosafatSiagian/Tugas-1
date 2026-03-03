/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/main/resources/templates/**/*.html",
    "./src/main/webapp/WEB-INF/views/**/*.jsp"
  ],
  theme: {
    extend: {
      colors: {
        primary: "#2563eb",
        secondary: "#1e3a8a",
        accent: "#f59e0b"
      }
    },
  },
  plugins: [],
}