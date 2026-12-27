# Student API

A small Spring Boot project for learning the standard structure.

## Run it

In PowerShell, from this folder (Maven is downloaded automatically):

    .\mvnw.cmd spring-boot:run

Open http://localhost:8080. Press Ctrl+C to stop. Run the tests with `.\mvnw.cmd test`.

## How a request travels

    Browser -> Controller -> Service -> Repository -> Database

## What each part does

| Path | Job |
|---|---|
| `pom.xml` | Lists the libraries and how to build the project |
| `StudentApiApplication.java` | The `main` method; starts everything |
| `controller/` | Maps URLs to Java methods |
| `service/` | Application rules |
| `repository/` | Reads and writes the database |
| `model/` | Classes stored as database tables |
| `dto/` | The JSON clients may send, with validation rules |
| `exception/` | Errors, such as "student not found" (404) |
| `config/` | Startup code; adds two sample students |
| `resources/application.properties` | Settings: port, database |
| `resources/static/` | The web page |
| `src/test/` | Automated tests |
| `Dockerfile` | Packages the app for a hosting platform |

Java code is under `src/main/java/com/example/studentapi`; resources are under `src/main/resources`.

## Endpoints

| Method | URL | Action |
|---|---|---|
| GET | `/api/students` | List all |
| GET | `/api/students/{id}` | Get one |
| POST | `/api/students` | Create |
| PUT | `/api/students/{id}` | Update |
| DELETE | `/api/students/{id}` | Delete |

## Deploy on Render

1. Push this folder to a GitHub repository.
2. On https://render.com choose New > Web Service and select the repository.
3. Render detects the `Dockerfile`. Choose the Free instance type and deploy.

The app has no login, so anyone with the link can change the data.
Data is kept in memory and resets whenever the app restarts.
