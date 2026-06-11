# jdbc-flyway-client-service

Java application for working with an H2 database using JDBC and Flyway migrations.

## Technologies

- Java 21
- Gradle
- JDBC
- H2 Database
- Flyway

## Description

The project uses Flyway to manage database migrations.
Database structure and test data are created automatically from migration files.

The application also provides CRUD operations for clients using JDBC.

## Structure

```text
src/main/resources/db/migration/
  V1__init_db.sql
  V2__populate_db.sql

src/main/java/
  Database.java
  DatabaseMigrationService.java
  Client.java
  ClientService.java
```

## Client operations

ClientService supports:

- create client
- get client by id
- update client name
- delete client
- get all clients

Input data is validated before executing database operations.

## Running

Run `DatabaseMigrationService` to execute Flyway migrations.

After migration, use `ClientService` methods to work with clients.