# Jewelry Website

A small jewelry shop. Users can see products, filter them by category, put them in a cart, and send an order. The cart lives in the browser. Orders are saved in the database.

## Patterns

- **Layers:** controller -> service -> repository -> database. Each layer has one job.
- **DTO:** requests and responses use DTO classes. Entities do not go out to the client.
- **Constructor injection:** dependencies come through the constructor. No field injection.
- **Central error handling:** custom exceptions and `@RestControllerAdvice` give one JSON error format.
- **Profiles:** H2 for local work, PostgreSQL with the `postgres` profile.
- **Seed data:** demo products are added on start if the table is empty.

## Technologies (8)

1. Java 17
2. Spring Boot 3.3.5
3. Spring Web / REST
4. Spring Data JPA + Hibernate
5. H2 (in memory) and PostgreSQL
6. Maven
7. Jakarta Bean Validation (`@Valid`)
8. Plain HTML, CSS and JavaScript (no frontend framework)

## Learning

I am learning two skills alongside this project:

- **Prompt engineering:** write clear tasks for AI, give context and examples, check the answer, and improve the prompt.
- **AI product development:** build small features with AI help, test them, and see if they really help the user.

My simple practice:

1. Learn one small topic at a time.
2. Use AI for code, tests, and docs, then review the result myself.
3. Save good prompts and use them again.
4. Write short notes about what I learned.

## Run

You need Java 17 and Maven.

```bash
mvn spring-boot:run
```

Open `http://localhost:8080/`.

H2 console: `http://localhost:8080/h2-console`
JDBC URL: `jdbc:h2:mem:jewelrydb`, user: `sa`, password: empty.

To use PostgreSQL, start the database and run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

To build a jar:

```bash
mvn package
java -jar target/jewelry-website-0.0.1-SNAPSHOT.jar
```
