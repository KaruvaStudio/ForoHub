# 📚 ForoHub API

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.5-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![JWT](https://img.shields.io/badge/JWT-Authentication-yellow)
![Flyway](https://img.shields.io/badge/Flyway-Migration-green)

## 📝 Descripción
ForoHub es una API REST desarrollada en Java con Spring Boot que simula el backend de un foro similar al de Alura. Permite a los usuarios registrarse, autenticarse y realizar operaciones CRUD sobre tópicos. La API utiliza autenticación basada en JWT y sigue las mejores prácticas de desarrollo con Spring.

## ✨ Funcionalidades
- 🔐 **Autenticación y registro** de usuarios con JWT.
- 📌 **CRUD de tópicos**:
  - Crear un nuevo tópico (requiere autenticación).
  - Listar todos los tópicos con paginación y filtro opcional por curso.
  - Ver detalles de un tópico específico.
  - Actualizar un tópico existente.
  - Eliminar un tópico.
- 📖 **Persistencia** con MySQL y Flyway para migraciones.
- ✅ Validaciones de negocio (tópicos duplicados, existencia de curso, etc.).
- 🧪 Manejo centralizado de excepciones.

## 🛠️ Tecnologías Utilizadas
- **Java 21**
- **Spring Boot 3.1.5**
  - Spring Web
  - Spring Data JPA
  - Spring Security
  - Flyway Migration
  - Validation
- **MySQL 8.0**
- **Maven**
- **Lombok**
- **JWT (java-jwt)**
- **Postman** (para pruebas)

## 📋 Prerrequisitos
- JDK 21 o superior
- MySQL 8.0
- Maven (o usar el wrapper incluido)
- Postman (para probar los endpoints)

## 🚀 Instalación y Ejecución

### 1. Clonar el repositorio

git clone https://github.com/tu-usuario/forohub.git
cd forohub

2. Configurar la base de datos

Crea una base de datos en MySQL:
sql

CREATE DATABASE forohub;

3. Configurar variables de entorno

Crea un archivo .env en la raíz del proyecto (¡no lo subas a GitHub!) o configura las variables directamente en tu sistema/IDE:
env

DB_URL=jdbc:mysql://localhost:3306/forohub?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
DB_USER=root
DB_PASSWORD=tu_contraseña
JWT_SECRET=clave_secreta_fuerte_para_firmar_tokens

4. Ejecutar la aplicación
bash

./mvnw spring-boot:run

La aplicación estará disponible en http://localhost:8080.

🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor, abre un issue para discutir cambios importantes antes de enviar un pull request.

✒️ Autor

Carolina Castrillon - GitHub
🎓 Agradecimientos

    Alura Latam por el curso y la inspiración.

    Comunidad Spring Boot por la documentación y ejemplos.





