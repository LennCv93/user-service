# User Service - LMS Tecsup

## 📋 Descripción

**User Service** es un microservicio desarrollado para el **Learning Management System (LMS)** de Tecsup. Este servicio es responsable de la gestión integral de usuarios en la plataforma, implementando los principios de **Clean Architecture** para garantizar mantenibilidad, escalabilidad y testabilidad.

El servicio proporciona operaciones CRUD para la gestión de usuarios, con integración a PostgreSQL y validaciones robustas en el dominio.

---

## 🚀 Características Principales

- ✅ **Gestión de Usuarios**: Crear y buscar usuarios
- ✅ **Validaciones de Negocio**: Validaciones en el dominio según reglas de negocio
- ✅ **Clean Architecture**: Separación clara de responsabilidades (Domain, Application, Infrastructure)
- ✅ **Base de Datos PostgreSQL**: Persistencia robusta y escalable
- ✅ **Migraciones Flyway**: Control de versiones de esquema de base de datos
- ✅ **API RESTful**: Endpoints bien definidos y documentados
- ✅ **Manejo de Excepciones**: Sistema centralizado de manejo de errores
- ✅ **Proyecto Microservicios**: Diseñado para operar en arquitectura de microservicios

---

## 🛠️ Stack Tecnológico

| Componente | Versión | Descripción |
|-----------|---------|------------|
| **Java** | 17 | Lenguaje de programación |
| **Spring Boot** | 3.5.16 | Framework base para aplicaciones Java |
| **Spring Data JPA** | - | Abstracción para acceso a datos |
| **PostgreSQL** | 12+ | Sistema de gestión de base de datos |
| **Flyway** | Latest | Control de versiones de base de datos |
| **Lombok** | Latest | Generación automática de código boilerplate |
| **Maven** | 3.6+ | Gestor de dependencias y construcción |

---

## 🏗️ Arquitectura

El proyecto implementa **Clean Architecture** con tres capas principales:

```
src/main/java/pe/tecsup/project/lms/user_service/
├── domain/                          # Capa de Dominio (Lógica de Negocio)
│   ├── model/
│   │   └── User.java               # Entidad de dominio con validaciones
│   └── repository/
│       └── UserRepository.java      # Contrato del repositorio
│
├── application/                     # Capa de Aplicación (Casos de Uso)
│   ├── usecases/
│   │   ├── CreateUserUseCase.java
│   │   └── FindUserByIdUseCase.java
│   ├── CreateUserUseCaseImpl.java
│   └── FindUserByIdUseCaseImpl.java
│
└── infrastructure/                  # Capa de Infraestructura
    ├── config/
    │   └── BeanConfiguration.java   # Configuración de Spring Beans
    ├── web/
    │   ├── controller/
    │   │   ├── UserController.java
    │   │   └── GlobalExceptionHandler.java
    │   └── dto/
    │       ├── request/
    │       │   └── UserRequest.java
    │       └── response/
    │           └── UserResponse.java
    └── persistence/
        ├── entity/
        │   └── UserEntity.java      # Entidad JPA (modelo de BD)
        ├── repository/
        │   └── UserJpaRepository.java
        ├── adapter/
        │   └── UserRepositoryAdapter.java
        └── mapper/
            └── UserMapper.java      # Mapeo entre modelos
```

### Explicación de Capas

- **Domain (Dominio)**: Contiene la lógica de negocio pura, sin dependencias externas. Define la entidad `User` con validaciones y reglas de negocio.

- **Application (Aplicación)**: Implementa los casos de uso del negocio. Coordina entre el dominio y la infraestructura para ejecutar operaciones solicitadas.

- **Infrastructure (Infraestructura)**: Maneja detalles técnicos como persistencia, APIs HTTP, configuración, etc.

---

## 📋 Requisitos Previos

- **Java 17** o superior
- **Maven 3.6** o superior
- **PostgreSQL 12** o superior
- **Git** (opcional, para control de versiones)

---

## ⚙️ Instalación y Configuración

### 1. Clonar el Repositorio

```bash
git clone https://github.com/LennCv93/user-service.git
cd user-service
```

### 2. Configurar Base de Datos PostgreSQL

Asegúrate de tener PostgreSQL en ejecución. Por defecto, el servicio espera:

- **Base de datos**: `user_service`
- **Usuario**: `homestead`
- **Contraseña**: `secret`
- **Host**: `localhost`
- **Puerto**: `5432`

Para cambiar estas credenciales, edita el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/user_service
spring.datasource.username=homestead
spring.datasource.password=secret
```

### 3. Compilar el Proyecto

```bash
./mvnw clean install
```

O en Windows:

```bash
mvnw.cmd clean install
```

---

## 🚀 Cómo Ejecutar

### Ejecución Local

```bash
./mvnw spring-boot:run
```

El servicio se iniciará en `http://localhost:8080`

### Construcción de JAR

```bash
./mvnw clean package
java -jar target/user-service-0.0.1-SNAPSHOT.jar
```

---

## 📡 API Endpoints

### Base URL
```
http://localhost:8080/api/users
```

### 1. Crear Usuario

**POST** `/api/users`

**Request Body:**
```json
{
  "email": "juan.perez@example.com",
  "firstName": "Juan",
  "lastName": "Pérez"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "email": "juan.perez@example.com",
  "firstName": "Juan",
  "lastName": "Pérez",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

**Posibles Errores:**
- `400 Bad Request`: Email, firstName o lastName vacíos o nulos
- `409 Conflict`: Email duplicado (único en la BD)

### 2. Obtener Usuario por ID

**GET** `/api/users/{id}`

**Parámetros:**
- `id` (path): ID del usuario (número entero)

**Response (200 OK):**
```json
{
  "id": 1,
  "email": "juan.perez@example.com",
  "firstName": "Juan",
  "lastName": "Pérez",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

**Posibles Errores:**
- `404 Not Found`: Usuario no existe

---

## 🗄️ Estructura de Base de Datos

### Tabla: `users`

```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP(6) without TIME ZONE DEFAULT now(),
    updated_at TIMESTAMP(6) without TIME ZONE DEFAULT now()
);
```

**Columnas:**
- `id`: Identificador único (generado automáticamente)
- `email`: Correo electrónico del usuario (único)
- `first_name`: Nombre del usuario
- `last_name`: Apellido del usuario
- `created_at`: Marca de tiempo de creación (por defecto ahora)
- `updated_at`: Marca de tiempo de última actualización (por defecto ahora)

### Migraciones de Base de Datos

Las migraciones se gestionan automáticamente con **Flyway**. Los archivos de migración se encuentran en:

```
src/main/resources/db/migration/
```

**Convención de nombres**: `V{VERSION}__{DESCRIPCION}.sql`

Ejemplo: `V1__create_users_table.sql`

---

## 📦 Dependencias Principales

```xml
<!-- Spring Boot Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- PostgreSQL Driver -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- Flyway for Database Migrations -->
<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-core</artifactId>
</dependency>

<!-- Lombok for Boilerplate -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>
```

---

## 🔄 Flujo de Operaciones

### Crear Usuario

```
Controller
    ↓
UserRequest (DTO)
    ↓
CreateUserUseCase (Aplicación)
    ↓
User.create() (Validaciones de Dominio)
    ↓
UserRepositoryAdapter (Infraestructura)
    ↓
UserJpaRepository (Persistencia)
    ↓
UserEntity (Modelo de BD)
    ↓
PostgreSQL
    ↓
UserResponse (DTO)
```

---

## ✅ Testing

Para ejecutar los tests:

```bash
./mvnw test
```

---

## 🤝 Integración con Microservicios

Este servicio está diseñado para ser parte de una arquitectura de microservicios. Para integrarlo:

1. **Service Discovery**: Registra el servicio en tu service discovery (Consul, Eureka, etc.)
2. **API Gateway**: Expón los endpoints a través de un API Gateway
3. **Communication**: Usa el puerto configurado (8080 por defecto)
4. **Health Check**: Implementa un endpoint `/actuator/health` (agregar actuator si es necesario)

---

## 📝 Variables de Entorno

Se pueden sobrescribir las propiedades mediante variables de entorno:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://db-host:5432/user_service
export SPRING_DATASOURCE_USERNAME=user
export SPRING_DATASOURCE_PASSWORD=password
```

---

## 🐛 Troubleshooting

### Error: `Connection refused` en PostgreSQL

**Solución**: Verifica que PostgreSQL esté en ejecución y que las credenciales en `application.properties` sean correctas.

### Error: `Database creation failed`

**Solución**: Asegúrate de que el usuario de PostgreSQL tiene permisos para crear bases de datos y que la base de datos `user_service` no existe (Flyway creará automáticamente si no existe).

### Error: `Table users already exists`

**Solución**: Esto indica que Flyway intentó ejecutar una migración ya aplicada. Verifica el estado de la tabla `flyway_schema_history` en PostgreSQL.

---

## 📚 Documentación Adicional

Para más información sobre los componentes individuales, consulta:

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Flyway](https://flywaydb.org/)
- [PostgreSQL](https://www.postgresql.org/docs/)

---

## 📄 Licencia

Este proyecto es parte del programa de Tecsup. Todos los derechos reservados.

---

## 👨‍💻 Autor

- **Nombre**: Lennin Cubas
- **Repositorio**: [LennCv93/user-service](https://github.com/LennCv93/user-service)

---

## 🗺️ Roadmap Futuro

- [ ] Agregar endpoints adicionales (Update, Delete)
- [ ] Implementar autenticación y autorización
- [ ] Agregar validaciones más robustas
- [ ] Implementar logging centralizado
- [ ] Agregar tests unitarios e integración
- [ ] Documentación con OpenAPI/Swagger
- [ ] Implementar circuit breaker para llamadas a otros servicios
- [ ] Agregar métrica y monitoreo

---

## 📞 Soporte

Para reportar issues o sugerencias, abre un issue en el repositorio de GitHub.

---

**Última actualización**: Julio 2026

