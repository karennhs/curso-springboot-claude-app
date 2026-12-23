# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Proyecto

API REST de ejemplo de un curso de Spring Boot: Spring Boot 4.2.1, Java 25, Maven y springdoc-openapi. La documentación y los textos visibles de la API están en español; los mensajes de commit, en inglés.

## Comandos

Usa siempre el Maven Wrapper (`mvn` no está instalado). En PowerShell:

```powershell
.\mvnw.cmd spring-boot:run                                    # arrancar en http://localhost:8080
.\mvnw.cmd compile                                            # compilar; reinicia la app si está en marcha
.\mvnw.cmd test                                               # todas las pruebas
.\mvnw.cmd test "-Dtest=HelloControllerTests"                 # una clase
.\mvnw.cmd test "-Dtest=HelloControllerTests#helloReturnsJson" # un método
.\mvnw.cmd package                                            # pruebas + JAR en target/
```

En Git Bash, Linux o macOS: `sh mvnw <goal>`. No hay linter configurado.

## Arquitectura

- Package base: `com.karen.course.cloud.springboot`. Los componentes deben colgar de él para que `Application` los detecte.
- Capas previstas: `controllers` → `services` → `repositories` → `entities`, con los DTO en `models`. Solo `controllers` tiene código; los demás packages contienen únicamente un `package-info.java`.
- No hay base de datos ni Spring Data JPA en el `pom.xml`. Para usar `entities` y `repositories` hay que añadir la dependencia, un driver y la configuración del datasource.
- `GET /api/hello` devuelve un `Map<String, Object>` a propósito, en lugar de un `record` o DTO. Es un `LinkedHashMap` para mantener el orden de los campos en el JSON.
- Los endpoints se documentan con anotaciones de Swagger (`@Tag`, `@Operation`). Swagger UI está en `/swagger-ui.html` y la especificación en `/v3/api-docs`.
- La configuración va en `application.properties`, no en YAML. Actuator solo expone `health` e `info`.

## Particularidades

- springdoc no está gestionado por el parent de Spring Boot: su versión se fija a mano en el `pom.xml` y debe ser compatible con la de Boot (la línea 3.x es la de Spring Boot 4).
- En Spring Boot 4, el starter web es `spring-boot-starter-webmvc` y `@WebMvcTest` se importa de `org.springframework.boot.webmvc.test.autoconfigure`.
- DevTools reinicia al cambiar las clases compiladas, no al guardar el `.java`. LiveReload está obsoleto desde Boot 4.1 y no se usa.
- Es frecuente que la app ya esté corriendo en el puerto 8080 desde otra terminal o el IDE. Compilar basta para que cargue los cambios; no detengas ese proceso.
- `HelloControllerTests` comprueba la estructura del JSON y no el texto exacto del saludo, que se edita a menudo.
- El README incluye una respuesta de ejemplo de `/api/hello`; actualízala si cambian los campos.
