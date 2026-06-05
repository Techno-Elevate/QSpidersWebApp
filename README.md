# QSpidersWebApp

Simple Spring Boot web application (Java 17, Maven).

## Requirements

- Java 17+
- Maven 3.9+

## Run

```bash
cd c:\Projects\GIT\QSpidersWebApp
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080)

## URLs

| URL | Behavior |
|-----|----------|
| `http://localhost:8080/hello?name=Alice` | Shows **Hello Alice** (name from query param) |
| `http://localhost:8080/static-content.html` | Static HTML page |
| `http://localhost:8080/greet` | Form — enter name, submit → **Hello &lt;name&gt;** |

## Build JAR

```bash
mvn clean package
java -jar target/qspiders-webapp-1.0.0-SNAPSHOT.jar
```
