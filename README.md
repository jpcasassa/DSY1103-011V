# DSY1103-011V

## 📌 Información del estudiante
- **Nombre:** Juan Pablo Casassa Urra
- **Carrera:** Ingeniería en Informática
- **Institución:** Duoc UC San Joaquín 
- **Asignatura:** FullStack I
- **Profesor:** Carlos Martinez

---

## 📖 Descripción del repositorio

Este repositorio contiene los proyectos desarrollados en la asignatura **FullStack I**, enfocados en la construcción de APIs REST utilizando **Spring Boot**.

---

## 🧩 Proyectos incluidos

### 🔹 first-api
API básica desarrollada en Spring Boot como introducción a la arquitectura por capas.

### 🔹 MiApi (categories)
API REST que permite la gestión de categorías, incluyendo:
- Obtener categorías (GET)
- Crear nuevas categorías (POST)

Implementa arquitectura **Controller - Service - Repository (CSR)** y almacenamiento en memoria.

### 🔹 Eventix
Microservicio backend desarrollado como evaluación práctica de la asignatura, orientado a la gestión de eventos.

Este proyecto permite administrar eventos mediante una API REST, incluyendo:

⚙️ Funcionalidades:
- Registrar nuevos eventos
- Listar eventos existentes
- Buscar eventos por ID
- Buscar eventos por tipo
- Actualizar eventos
- Eliminar eventos
- Validación de datos de entrada
- Control de IDs duplicados

🟢 Endpoints principales:
- `POST /api/v1/eventos`
- `GET /api/v1/eventos`
- `GET /api/v1/eventos/{id}`
- `GET /api/v1/eventos/tipo/{tipo}`
- `PUT /api/v1/eventos/{id}`
- `DELETE /api/v1/eventos/{id}`

🚀 Características técnicas:
- Arquitectura CSR
- Persistencia en memoria con HashMap
- Validaciones con `@Valid`, `@NotNull`, `@NotBlank`
- Respuestas HTTP adecuadas (200, 201, 400, 404)
---

## ⚙️ Tecnologías utilizadas
- Java
- Spring Boot
- Maven
- Lombok

---

## 🚀 Cómo ejecutar el proyecto

1. Clonar el repositorio
2. Abrir en IntelliJ o Visual Studio Code
3. Ejecutar la clase principal (`MiApiApplication`) 🟢▶️
4. Acceder en el navegador a:
   http://localhost:8080/api/categories

5. Probar endpoints con Thunder Client (VS Code):

   🔹 GET (obtener categorías)
   - Método: GET
   - URL: http://localhost:8080/api/categories
   - Resultado: lista de categorías en formato JSON

   🔹 POST (crear categoría)
   - Método: POST
   - URL: http://localhost:8080/api/categories
   - Body (JSON):
     {
       "name": "Ejemplo",
       "description": "Descripción de ejemplo"
     }

   - Resultado: categoría creada con ID asignado automáticamente
