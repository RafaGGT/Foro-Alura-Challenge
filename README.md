# Foro Alura Challenge

API REST para un foro de aprendizaje. El código organiza recursos de cursos, tópicos, respuestas y usuarios, e incorpora autenticación, validaciones y persistencia.

## Tecnologías

- Java 17 y Spring Boot 3.5.3.
- Spring Web, Spring Data JPA, Spring Security y Bean Validation.
- MySQL y Flyway para la persistencia y migraciones.
- Maven Wrapper incluido.

## Configuración y ejecución

Configura una base de datos MySQL para la aplicación y revisa `src/main/resources/application.properties`. Allí se utilizan propiedades `spring.datasource.*` y `api.security.secret`; aporta valores propios para tu entorno y no compartas secretos.

```bash
./mvnw spring-boot:run
```

Pruebas:

```bash
./mvnw test
```

## Estructura

- `src/main/java/.../controller/`: controladores de autenticación y recursos del foro.
- `src/main/java/.../domain/`: entidades, DTO, repositorios y validaciones.
- `src/main/resources/`: configuración y migraciones de base de datos.
- `src/test/`: pruebas de Spring Boot.
