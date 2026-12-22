# Docker y GitHub Actions sobre una API Spring Boot

Proyecto de práctica de herramientas. Consolida una API REST con Spring Boot, JPA y validación, y da el paso siguiente: **empaquetarla con Docker, levantarla junto a PostgreSQL con Docker Compose y comprobarla en cada push con GitHub Actions**.

## Qué contiene

- API de productos: `GET /api/productos` y `POST /api/productos` (con validación), más `GET /actuator/health`.
- `Dockerfile` en dos etapas: compila con Maven + JDK 21 y la imagen final lleva solo el JRE, el jar y un usuario sin privilegios.
- `docker-compose.yml`: la aplicación y PostgreSQL 16, con healthcheck en la base de datos para que la app espere a que esté lista y volumen para conservar los datos.
- `.github/workflows/ci.yml`: en cada push a `main` y en cada pull request compila, ejecuta los tests con JDK 21 y comprueba que la imagen Docker se construye.

## Cómo ejecutarlo

Con Docker Compose (aplicación + PostgreSQL):

```bash
docker compose up --build
curl http://localhost:8080/api/productos
curl -X POST http://localhost:8080/api/productos -H "Content-Type: application/json" -d '{"nombre":"Teclado","precio":29.99}'
```

Sin Docker, con H2 en memoria:

```bash
mvn spring-boot:run
```

Tests: `mvn test`.
