# Gestor de solicitudes

API REST para registrar y consultar solicitudes internas de una empresa. Proyecto en desarrollo.

## Tecnologías
Java 21, Spring Boot, Spring Data JPA, H2 y Maven.

## Funciona hoy
- `POST /api/solicitudes`: registra una solicitud.
- `GET /api/solicitudes`: lista las solicitudes.
- Los datos se conservan al reiniciar.

## Cómo ejecutarlo (Windows)
```
.\mvnw.cmd spring-boot:run
```
Luego abrir http://localhost:8080/api/solicitudes

## Próximos pasos
Cambio de estados, validaciones, pruebas, clasificación con IA y despliegue en la nube.