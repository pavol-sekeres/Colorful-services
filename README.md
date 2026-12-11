# Colorful-services

Colorful-services is a Maven project containing two Spring Boot applications. The server exposes colors through a REST API, and the client can retrieve colors from the server or its own database. Docker and Kubernetes manifests are included to build and deploy the applications to a local Kind cluster for testing.

## What you need

- Docker
- Java 25 and Maven
- Your favorite IDE
- Kind and `kubectl` for the local Kubernetes deployment

## Start SQL Server 2025

Run the official Microsoft SQL Server 2025 container image:

```bash
docker run --name sql2025 --hostname sql2025 \
  -e ACCEPT_EULA=Y \
  -e MSSQL_PID=Developer \
  -e MSSQL_SA_PASSWORD='YourStrong!Passw0rd' \
  -p 1433:1433 \
  -d mcr.microsoft.com/mssql/server:2025-latest
```

Replace the example password with your own strong password. Connect to the instance from your preferred SQL client and create the databases used by the applications:

```sql
CREATE DATABASE ColorServerDb;
GO
CREATE DATABASE ColorClientDb;
GO
```

The applications use these databases by default on `localhost:1433`, with the `sa` account. Configure `COLORFUL_SERVER_DB_URL`, `COLORFUL_CLIENT_DB_URL`, `COLORFUL_SERVER_DB_USERNAME`, and `COLORFUL_CLIENT_DB_USERNAME` as needed for your environment. Set the datasource passwords in each application's `application.properties`.

## Build and seed sample colors

Build both applications from the repository root:

```bash
mvn clean package
```

Start each Spring Boot application from your IDE (or run its packaged JAR). Hibernate creates the color tables on startup. Then run [`sql/seed-colors.sql`](sql/seed-colors.sql) in your SQL client to add sample colors to both databases.

The server provides `GET /api/colors/{id}`. The client provides `GET /api/colors/{id}` to fetch a color from the server and `GET /api/local/colors/{id}` to fetch one from its local database.

## Local Kubernetes

The `kubernetes/` directory contains the Kind cluster configuration and Kubernetes manifests. The deployment manifest references container images in the configured registry; build and load or push the application images before deploying to Kind.
