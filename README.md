# jdbc-h2-manager

Java application for working with an H2 database using JDBC.

## Technologies

- Java 21
- Gradle
- JDBC
- H2 Database

## Description

The project creates and fills a database using SQL scripts.
It also executes SELECT queries and maps results to Java objects.

Database connection is implemented using the Singleton pattern.
SQL queries are executed with PreparedStatement.

## Structure

```text
sql/
  init_db.sql
  populate_db.sql
  select queries

src/main/java/
  Database.java
  DatabaseInitService.java
  DatabasePopulateService.java
  DatabaseQueryService.java
```

## Running

1. Run `DatabaseInitService` to create database tables.
2. Run `DatabasePopulateService` to insert test data.
3. Run `DatabaseQueryService` to execute SELECT queries.

All SQL files are stored in the `sql` directory.