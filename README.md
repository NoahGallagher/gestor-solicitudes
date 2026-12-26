# Gestor de solicitudes con IA

Sistema web para registrar y dar seguimiento a solicitudes internas. Usa IA para sugerir su categoría y prioridad.

**Demo:** https://gestor-solicitudes-afjz.onrender.com (puede tardar un minuto en despertar)

En la nube usa PostgreSQL y Docker; en local usa H2.

## Funciones
- Registro y listado de solicitudes desde un panel web.
- Cambio de estado: nueva, en proceso, observada y cerrada.
- Clasificación automática con Gemini.
- Validación de datos.
- Pruebas automáticas.

## Tecnologías
Java 21, Spring Boot, Spring Data JPA, H2, HTML, CSS, JavaScript y Maven.

## Ejecución (Windows PowerShell)
Para usar la IA se necesita una clave propia de Gemini; sin ella las solicitudes quedan sin clasificar.
```
$env:GEMINI_API_KEY="tu_clave"
.\mvnw.cmd spring-boot:run
```
Abrir http://localhost:8080

## Pruebas
```
.\mvnw.cmd test
```