# spring-boot-crash-course-main

- [Overview](#overview)
- [Purpose](#purpose)
- [Technical Summary](#technical-summary)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Installation and Execution Instructions](#installation-and-execution-instructions)
- [Technical Summary of Classes and Layer Relationships](#technical-summary-of-classes-and-layer-relationships)
- [License](#license)
- [Contact Information](#contact-information)

## Overview

This repository contains a Spring Boot application with a minimal REST surface and supporting components. The codebase includes an application entry point that exposes a root GET endpoint and a controller that exposes CRUD-style endpoints for managing "software engineer" resources. The project includes configuration for a PostgreSQL datasource and configuration properties referencing Spring AI OpenAI integration.

## Purpose

Provide a small demonstrator Spring Boot service that:
- Exposes a root GET endpoint returning a plain text greeting.
- Exposes CRUD-style REST endpoints under /api/v1/software-engineers.
- Includes Spring Data JPA on the classpath and PostgreSQL configuration for runtime persistence.
- Shows integration points for Spring AI OpenAI starter via configuration property presence and a corresponding service class file.

## Technical Summary

Aspect | Value
--- | ---
Language | Java (project contains .java sources; pom.properties declare java.version=21)
Framework | Spring Boot 3.4.2 (parent in pom.xml)
Build System | Maven (pom.xml present)
Core Spring Starters | spring-boot-starter-web, spring-boot-starter-data-jpa (declared in pom.xml)
Spring AI | spring-ai-openai-spring-boot-starter (spring-ai.version = 1.0.0-M5 in pom.xml)
Database | PostgreSQL (dependency and docker-compose postgres service)
Containerization | docker-compose.yml with postgres service
API Documentation | OpenAPI annotations present (io.swagger.v3.oas.annotations used in source)
Testing | spring-boot-starter-test present (test directory and ApplicationTests.java detected)
Security | No Spring Security configuration detected in repository files
CI/CD | No CI/CD configuration files detected

## Technologies Used

- Java (property java.version=21 declared in pom.xml)
- Spring Boot 3.4.2 (parent pom)
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-ai-openai-spring-boot-starter (spring-ai.version = 1.0.0-M5)
- PostgreSQL (runtime dependency and docker-compose image: postgres:latest)
- Maven (pom.xml; spring-boot-maven-plugin configured)
- OpenAPI annotations (io.swagger.v3.oas.annotations referenced in source)
- spring-boot-starter-test (test dependency; tests under src/test/java)
- Docker Compose (docker-compose.yml defines postgres service)

## Project Structure

The primary Java sources and top-level project layout (as detected) are:

~~~
java/
└── com/
    └── amigoscode/
        ├── AiService.java
        ├── Application.java
        ├── SoftwareEngineer.java
        ├── SoftwareEngineerController.java
        ├── SoftwareEngineerRepository.java
        └── SoftwareEngineerService.java
~~~

Key files (based on repository evidence):

- Application.java
  - Main Spring Boot application class.
  - Annotated with @SpringBootApplication and @RestController.
  - Defines a root GET endpoint returning "Hello World Spring Boot".
  - Contains OpenAPI annotations (io.swagger.v3.oas.annotations) on the endpoint.

- SoftwareEngineerController.java
  - REST controller mapped to /api/v1/software-engineers.
  - Exposes GET (list), GET by id, POST, PUT, DELETE endpoints.
  - Delegates operations to SoftwareEngineerService via constructor injection.
  - Uses OpenAPI annotations for operation metadata.

- SoftwareEngineerService.java
  - Present in source root; SoftwareEngineerController invokes methods on this service:
    - getAllSoftwareEngineers()
    - getSoftwareEngineerById(Integer)
    - insertSoftwareEngineer(SoftwareEngineer)
    - deleteSoftwareEngineer(Integer)
    - updateSoftwareEngineer(Integer, SoftwareEngineer)

- SoftwareEngineerRepository.java
  - Present in source root. The project declares spring-boot-starter-data-jpa in pom.xml; repository file exists in source tree.

- SoftwareEngineer.java
  - Present in source root as a domain/model type representing software engineer data.

- AiService.java
  - Present in source root. The project includes spring-ai-openai-spring-boot-starter and application.properties declares spring.ai.openai.api-key, indicating a configuration surface for Spring AI OpenAI integration.

Configuration files and runtime-related artifacts detected:

- pom.xml (Maven build file; parent spring-boot-starter-parent:3.4.2; dependencies include spring-boot-starter-web, spring-boot-starter-data-jpa, spring-ai-openai-spring-boot-starter, postgresql runtime, and spring-boot-starter-test)
- src/main/resources/application.properties
  - spring.datasource.url=jdbc:postgresql://localhost:5332/amigos
  - spring.datasource.username=amigoscode
  - spring.datasource.password=password
  - spring.jpa.hibernate.ddl-auto=create-drop
  - spring.ai.openai.api-key=${OPEN_AI_KEY}

- docker-compose.yml
  - Defines a postgres service using image postgres:latest with port mapping "5332:5432" and credentials that match application.properties.

- Tests
  - src/test/java contains ApplicationTests.java and spring-boot-starter-test is declared as a test dependency.

## Installation and Execution Instructions

Prerequisites
- Maven is required to build the project (pom.xml present).
- Docker and Docker Compose are required to run the provided docker-compose.yml for the PostgreSQL service if you choose to run the database in a container.
- An OpenAI API key environment variable is referenced by application.properties as OPEN_AI_KEY; set this environment variable if you intend to exercise the Spring AI/OpenAI integration.

Recommended run sequence (explicit commands):

1. Start the PostgreSQL service defined in docker-compose.yml (optional if you provide your own database):
~~~
docker-compose up -d
~~~

The docker-compose.yml defines a postgres service exposing port 5332 on the host and sets POSTGRES_USER=amigoscode and POSTGRES_PASSWORD=password, which correspond to application.properties.

2. Set the OpenAI API key environment variable required by application.properties (only if you use AI features):
~~~
export OPEN_AI_KEY=your_openai_api_key_here
~~~
(Use the appropriate method to set environment variables for your shell or operating system.)

3. Build the project with Maven:
~~~
mvn clean package
~~~

4. Run the application using the Spring Boot Maven plugin:
~~~
mvn spring-boot:run
~~~

Notes:
- application.properties contains datasource configuration pointing to jdbc:postgresql://localhost:5332/amigos with credentials amigoscode/password. Adjust your environment or properties if you need different settings.
- The repository includes the spring-boot-maven-plugin in the build configuration; use Maven commands shown above to build and run.
- To run tests:
~~~
mvn test
~~~

## Technical Summary of Classes and Layer Relationships

- Application (com.amigoscode.Application)
  - Responsibilities: application entry point and a simple root GET endpoint that returns a plain text greeting.
  - Annotations visible: @SpringBootApplication, @RestController, @GetMapping; OpenAPI annotations present on the endpoint.

- SoftwareEngineerController (com.amigoscode.SoftwareEngineerController)
  - Responsibilities: exposes REST endpoints under /api/v1/software-engineers for CRUD-like operations.
  - Mapped endpoints (detected):
    - GET /api/v1/software-engineers
    - GET /api/v1/software-engineers/{id}
    - POST /api/v1/software-engineers
    - PUT /api/v1/software-engineers/{id}
    - DELETE /api/v1/software-engineers/{id}
  - Interaction: delegates business operations to SoftwareEngineerService via constructor injection.

- SoftwareEngineerService (com.amigoscode.SoftwareEngineerService)
  - Responsibilities: provides methods invoked by the controller. Method names invoked in controller:
    - getAllSoftwareEngineers()
    - getSoftwareEngineerById(Integer)
    - insertSoftwareEngineer(SoftwareEngineer)
    - deleteSoftwareEngineer(Integer)
    - updateSoftwareEngineer(Integer, SoftwareEngineer)

- SoftwareEngineerRepository (com.amigoscode.SoftwareEngineerRepository)
  - Present in the source tree. The project includes spring-boot-starter-data-jpa as a dependency, indicating that data access via Spring Data JPA may be available to repository classes present in the codebase.

- SoftwareEngineer (com.amigoscode.SoftwareEngineer)
  - Present as a model/domain type used by controller and service layers.

- AiService (com.amigoscode.AiService)
  - Present in the source tree. The project declares spring-ai-openai-spring-boot-starter and application.properties contains spring.ai.openai.api-key, indicating configuration for Spring AI OpenAI integration is present in repository.

Relationships:
- HTTP requests are received by controllers (Application root endpoint and SoftwareEngineerController).
- SoftwareEngineerController delegates to SoftwareEngineerService for business operations.
- SoftwareEngineerService is expected to interact with SoftwareEngineerRepository for data operations (repository file present and Spring Data JPA dependency declared).
- Configuration for PostgreSQL is present in application.properties and docker-compose.yml aligns with those values.

## License

License information is not specified in this repository.

## Contact Information

Project Maintainer: Not specified in repository metadata.