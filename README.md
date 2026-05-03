# DB_SGA

Spring Boot MVC application with JSP frontend for managing students and courses.

## Requirements
- Java 17
- Maven
- MySQL

## Setup
1. Create the database:

```sql
CREATE DATABASE db_sga;
```

2. Update database credentials in src/main/resources/application.properties.

3. Run the application:

```bash
mvn spring-boot:run
```

4. Open http://localhost:8080/students
