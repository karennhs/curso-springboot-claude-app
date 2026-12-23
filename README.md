# 1-spring-app

API REST de ejemplo creada con **Spring Boot 4** y **Java 25** como parte de un curso de Spring Boot. Es un proyecto base para practicar: incluye un primer endpoint que devuelve JSON, documentación interactiva con Swagger UI, monitorización con Actuator y reinicio automático durante el desarrollo.

## Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 25 | Lenguaje |
| Spring Boot | 4.2.1 | Framework principal |
| Spring Web (MVC) | la de Spring Boot | API REST |
| springdoc-openapi | 3.2.1 | Documentación OpenAPI y Swagger UI |
| Spring Boot Actuator | la de Spring Boot | Estado de la aplicación |
| Spring Boot DevTools | la de Spring Boot | Reinicio automático en desarrollo |
| Maven | incluido con Maven Wrapper | Compilación y dependencias |

## Requisitos

- JDK 25, con la variable `JAVA_HOME` apuntando a su carpeta.
- No hace falta instalar Maven: el wrapper lo descarga la primera vez.

## Cómo ejecutarlo

```bash
git clone https://github.com/karennhs/curso-springboot-claude-app.git
cd curso-springboot-claude-app
```

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

En Linux o macOS:

```bash
sh mvnw spring-boot:run
```

La aplicación arranca en http://localhost:8080.

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/hello` | Devuelve un saludo y la fecha actual en JSON |
| GET | `/swagger-ui.html` | Swagger UI, para ver y probar la API |
| GET | `/v3/api-docs` | Especificación OpenAPI en JSON |
| GET | `/actuator/health` | Estado de la aplicación |
| GET | `/actuator/info` | Información de la aplicación |

Ejemplo de respuesta de `GET /api/hello`:

```json
{
  "message": "Hola desde Spring Boot 4, ¡qué tal! ¿cómo estás? desde un map Yo bien",
  "date": "2026-12-23"
}
```

## Estructura del proyecto

```text
src/main/java/com/karen/course/cloud/springboot
├── Application.java    Clase principal
├── controllers         Controladores REST
├── services            Lógica de negocio
├── repositories        Acceso a datos
├── entities            Entidades de persistencia
└── models              Modelos y DTO de la API
```

Por ahora solo `controllers` contiene código. Los demás packages están preparados para las siguientes etapas del curso.

La configuración está en `src/main/resources/application.properties`.

## Reinicio automático

DevTools reinicia la aplicación cuando cambian las clases compiladas. Activa la compilación automática en tu IDE o, con la aplicación en marcha, compila desde otra terminal:

```powershell
.\mvnw.cmd compile
```

## Pruebas

```powershell
.\mvnw.cmd test
```

## Generar el JAR

```powershell
.\mvnw.cmd package
java -jar target/1-spring-app-0.0.1-SNAPSHOT.jar
```
