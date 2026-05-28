# Tienda - Spring Boot

Aplicación web de gestión de productos y categorías desarrollada con Spring Boot.

## Tecnologías

- Java 21
- Spring Boot 3.4
- MySQL
- Spring Data JPA
- Thymeleaf + Bootstrap
- OpenAPI / Swagger

## Entidades

- Producto — SKU, nombre, precio, stock, imagen, categoría
- Categoría — UUID, nombre, descripción, activa

## Funcionalidades

- CRUD de productos con interfaz web
- Búsqueda y filtrado de productos
- API REST completa para productos y categorías
- Documentación automática con Swagger

## Configuración

1. Crear base de datos MySQL llamada tienda
2. Configurar usuario y contraseña en application.properties
3. Ejecutar la aplicación — las tablas se crean automáticamente

## URLs

- Interfaz web: `localhost:8080/productos`
- Swagger: `localhost:8080/swagger-ui/index.html`
- API REST: `localhost:8080/api/productos` y `localhost:8080/api/categorias`