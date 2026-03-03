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
📁 Estructura del Proyecto
text

forohub/
├── src/main/java/com/aluracursos/forohub/
│   ├── ForohubApplication.java
│   ├── controller/
│   │   ├── AuthenticationController.java
│   │   ├── TopicoController.java
│   │   └── UsuarioController.java
│   ├── domain/
│   │   ├── curso/
│   │   ├── perfil/
│   │   ├── respuesta/
│   │   ├── topico/
│   │   └── usuario/
│   ├── infra/
│   │   ├── exception/
│   │   └── security/
│   └── service/
├── src/main/resources/
│   ├── application.properties
│   ├── db/migration/
│   │   └── V1__create-tables-forohub.sql
│   └── static/
└── pom.xml

🔧 Endpoints de la API
Autenticación y Usuarios
Método	Endpoint	Descripción	Autenticación
POST	/usuarios	Registrar un nuevo usuario	❌ No
POST	/login	Iniciar sesión, obtener token	❌ No
Tópicos
Método	Endpoint	Descripción	Autenticación
GET	/topicos	Listar todos los tópicos (paginado)	✅ Sí
GET	/topicos/{id}	Obtener detalles de un tópico	✅ Sí
POST	/topicos	Crear un nuevo tópico	✅ Sí
PUT	/topicos/{id}	Actualizar un tópico existente	✅ Sí
DELETE	/topicos/{id}	Eliminar un tópico	✅ Sí


📦 Ejemplos de Peticiones y Respuestas (con Postman)

A continuación se muestran ejemplos de uso de la API con capturas de Postman. (Reemplaza las rutas de las imágenes con las tuyas)
Registro de usuario


    POST /usuarios

    Body:

json

{
    "email": "usuario@example.com",
    "contrasena": "123456"
}

Login (obtener token)


    POST /login

    Body:

json

{
    "email": "usuario@example.com",
    "contrasena": "123456"
}

    Respuesta:

json

{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}

Crear un tópico


    POST /topicos

    Headers: Authorization: Bearer <token>

    Body:

json

{
    "titulo": "Duda sobre Spring Security",
    "mensaje": "¿Cómo configurar JWT correctamente?",
    "cursoId": 1
}

Listar tópicos


    GET /topicos

    Headers: Authorization: Bearer <token>

Detalle de un tópico


    GET /topicos/1

    Headers: Authorization: Bearer <token>

Actualizar un tópico


    PUT /topicos/1

    Headers: Authorization: Bearer <token>

    Body:

json

{
    "titulo": "Duda resuelta sobre Spring Security",
    "mensaje": "Ya configuré JWT correctamente",
    "cursoId": 1
}

Eliminar un tópico


    DELETE /topicos/1

    Headers: Authorization: Bearer <token>

    Respuesta: 204 No Content

🧪 Validaciones implementadas

    Registro de usuario: el email debe ser único.

    Creación/actualización de tópico:

        Campos obligatorios: título, mensaje, curso.

        No se permite crear un tópico con el mismo título y mensaje que uno existente.

        El curso debe existir en la base de datos.

        El autor se obtiene del token (no se recibe en el body).

🗄️ Modelo de Base de Datos

    usuarios: id, email, contraseña, rol, activo, fecha_registro.

    perfiles: id, nombre, teléfono, activo, usuario_id (relación 1:1 con usuario).

    cursos: id, nombre, categoría.

    topicos: id, título, mensaje, fecha_creación, status, usuario_id, curso_id, activo.

    respuestas: (opcional, para futura implementación).

🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor, abre un issue para discutir cambios importantes antes de enviar un pull request.
📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo LICENSE para más detalles.
✒️ Autor

Carolina Castrillon - GitHub
🎓 Agradecimientos

    Alura Latam por el curso y la inspiración.

    Comunidad Spring Boot por la documentación y ejemplos.

Screenshots de las respuestas en POSTMAN



