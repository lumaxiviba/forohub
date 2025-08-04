# 🚀 ForoHub - API REST para Gestión de Tópicos

> API REST con Spring Boot para un foro de discusión. Autenticación con JWT, seguridad con Spring Security y base de datos MySQL.

[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.1.0-green?logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
[![Java 17](https://img.shields.io/badge/Java-17+-blue?logo=openjdk&logoColor=white)](https://openjdk.org/)

## 📚 Descripción
**ForoHub** es una API backend que permite gestionar tópicos de un foro. Usuarios autenticados pueden crear, actualizar y eliminar tópicos. Visitantes pueden listar y ver detalles. Desarrollado con buenas prácticas de arquitectura y seguridad.

## ✅ Características
- CRUD de tópicos (título, mensaje, autor, curso)
- Autenticación con JWT y Spring Security
- Contraseñas encriptadas con BCrypt
- Validación de datos con Jakarta Validation
- Migraciones automáticas con Flyway
- Paginación y manejo de errores global

## 🛠️ Tecnologías
- **Java 17+**
- **Spring Boot 3**
- **Spring Security + JWT**
- **MySQL + JPA/Hibernate**
- **Flyway**
- **Maven**
- **Lombok**

## 🏗️ Estructura del Proyecto
src/main/java/com/lumaxiviba/forohub
├── controller/             
│   ├── TopicoController.java
│   └── AutenticacionController.java
├── domain/                 
│   ├── topico/             
│   │   ├── Topico.java
│   │   ├── DatosRegistroTopico.java
│   │   ├── DatosActualizacionTopico.java
│   │   └── TopicoRepository.java
│   └── usuario/            
│       ├── Usuario.java
│       ├── DatosAutenticacionUsuario.java
│       ├── UsuarioRepository.java
│       └── AutenticacionService.java
├── infra/security/         
│   ├── SecurityConfiguration.java
│   ├── SecurityFilter.java
│   └── TokenService.java
├── infra/exceptions/
│   └── GlobalExceptionHandler.java
└── ForoHubApplication.java

## 🔒 Seguridad
Todos los endpoints de escritura requieren JWT en el header:  
`Authorization: Bearer <token>`

## 📦 Instalación
1. Clona el repositorio:
   git clone https://github.com/lumaxiviba/forohub.git
   cd forohub

2. Configura `src/main/resources/application.yml` con tus credenciales de MySQL:
   spring:
   datasource:
   url: jdbc:mysql://localhost:3306/forohub_db?useSSL=false&serverTimezone=UTC
   username: root
   password: tu_contraseña
   jpa:
   hibernate:
   ddl-auto: validate
   show-sql: true

3. Ejecuta:
   ./mvnw spring-boot:run

Servidor disponible en http://localhost:8080

## 🧪 Endpoints clave
| Método | Ruta             | Descripción               | Autenticado |
|--------|------------------|---------------------------|-------------|
| POST   | /usuarios        | Registrar usuario         | No          |
| POST   | /login           | Iniciar sesión (JWT)      | No          |
| GET    | /topicos         | Listar tópicos            | No          |
| POST   | /topicos         | Crear tópico              | Sí          |
| PUT    | /topicos/{id}    | Actualizar tópico         | Sí          |
| DELETE | /topicos/{id}    | Eliminar tópico           | Sí          |

## 📂 Migraciones
Las migraciones están en `src/main/resources/db/migration` (ej: V1__crear_tablas.sql). Flyway las aplica automáticamente al iniciar.

## 📄 Licencia
MIT – Puedes usarlo libremente.

## 🙌 Autor
**lumaxiviba** | GitHub: [@lumaxiviba](https://github.com/lumaxiviba)