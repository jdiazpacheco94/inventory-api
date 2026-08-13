# Inventory API

API REST para la gestión de un inventario de productos organizados por categoría, construida con Spring Boot y PostgreSQL.

Este proyecto forma parte de mi portafolio como desarrollador Backend Java Jr.

## Características

- CRUD completo de Productos y Categorías.
- Actualización total (`PUT`) y parcial (`PATCH`) de productos.
- Paginación y ordenamiento en el listado de productos.
- Validación de datos de entrada con Bean Validation.
- Manejo centralizado de errores con respuestas JSON consistentes.
- Documentación interactiva de la API con Swagger/OpenAPI.

## Tecnologías utilizadas

- Java 17
- Spring Boot 4.1.0
- Spring Data JPA
- PostgreSQL
- Bean Validation
- Lombok
- Springdoc OpenAPI (Swagger)
- Maven

## Arquitectura

El proyecto sigue una arquitectura en capas:

```
Controller  →  Service  →  Repository  →  Base de datos
```

- **Controller**: recibe las peticiones HTTP y devuelve las respuestas, sin lógica de negocio.
- **Service**: contiene las reglas de negocio y validaciones.
- **Repository**: acceso a datos, extendiendo `JpaRepository`.
- **DTOs**: separan lo que la API expone de las entidades internas.
- **Exception Handling**: manejo centralizado de errores con `@RestControllerAdvice`.

## Cómo levantar el proyecto localmente

### Requisitos previos

- Java 17 o superior
- Maven
- PostgreSQL instalado y corriendo

### Pasos

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/inventory-api.git
   cd inventory-api
   ```

2. Crea una base de datos en PostgreSQL llamada `inventory_db`.

3. Copia el archivo de configuración de ejemplo y renómbralo:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```

4. Edita `src/main/resources/application.properties` con tu usuario y contraseña de PostgreSQL.

5. Ejecuta el proyecto:
   ```bash
   ./mvnw spring-boot:run
   ```

6. La API estará disponible en `http://localhost:8080`.

7. La documentación interactiva (Swagger) estará disponible en:
   ```
   http://localhost:8080/swagger-ui.html
   ```

## Endpoints principales

### Productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/products` | Lista todos los productos |
| GET | `/products/paged` | Lista productos con paginación y ordenamiento |
| GET | `/products/{id}` | Obtiene un producto por su ID |
| POST | `/products` | Crea un nuevo producto |
| PUT | `/products/{id}` | Actualiza un producto completo |
| PATCH | `/products/{id}` | Actualiza parcialmente un producto |
| DELETE | `/products/{id}` | Elimina un producto |

### Categorías

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/categories` | Lista todas las categorías |
| GET | `/categories/{id}` | Obtiene una categoría por su ID |
| POST | `/categories` | Crea una nueva categoría |
| PUT | `/categories/{id}` | Actualiza una categoría |
| DELETE | `/categories/{id}` | Elimina una categoría (falla si tiene productos asociados) |

## Datos de prueba

El proyecto incluye un archivo `import.sql` con datos de ejemplo (categorías y productos) que se cargan automáticamente al iniciar la aplicación.

## Autor

Jesús Ángel Díaz Pacheco
