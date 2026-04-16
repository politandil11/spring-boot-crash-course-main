# Architecture Document
Project: spring-boot (com.amigoscode:spring-boot)

## Table of Contents
- [1. Architecture Overview](#1-architecture-overview)
- [2. Technical Summary](#2-technical-summary)
- [3. Functional Scope](#3-functional-scope)
- [4. Application Structure and Layer Responsibilities](#4-application-structure-and-layer-responsibilities)
- [5. API and Entry Points](#5-api-and-entry-points)
- [6. Domain and Data Model](#6-domain-and-data-model)
- [7. Persistence and Data Access](#7-persistence-and-data-access)
- [8. Security Architecture](#8-security-architecture)
- [9. External Integrations and Communication Points](#9-external-integrations-and-communication-points)
- [10. Configuration and Runtime Considerations](#10-configuration-and-runtime-considerations)
- [11. Observability, Testing and Delivery Evidence](#11-observability-testing-and-delivery-evidence)
- [12. Architectural Patterns and Implementation Characteristics](#12-architectural-patterns-and-implementation-characteristics)
- [13. Risks, Constraints and Technical Notes](#13-risks-constraints-and-technical-notes)
- [14. Recommendations](#14-recommendations)
- [15. Conclusion](#15-conclusion)

1. Architecture Overview

This repository is a Spring Boot application that exposes REST endpoints and persists a SoftwareEngineer entity using Spring Data JPA to a PostgreSQL database. The project includes an AI integration via the Spring AI OpenAI starter (used through a ChatClient) to enrich new SoftwareEngineer records with a generated learning-path recommendation. The project includes a docker-compose file that provisions a PostgreSQL service used by the application configuration.

2. Technical Summary

<table style="border-collapse:collapse;width:100%;table-layout:auto"><thead><tr><th style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Aspect</th><th style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Details</th></tr></thead><tbody><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Language</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Java 21 (pom.xml property: java.version=21)</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Framework</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Spring Boot 3.4.2 (parent in pom.xml)</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Build System</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Maven (pom.xml)</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Core Dependencies</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">spring-boot-starter-web, spring-boot-starter-data-jpa, org.postgresql (runtime), spring-ai-openai-spring-boot-starter</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Database</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">PostgreSQL (dependency + datasource URL in application.properties; docker-compose provides a postgres service)</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Persistence</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Spring Data JPA (SoftwareEngineerRepository extends JpaRepository); Hibernate settings present in application.properties</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">API Documentation</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">OpenAPI annotations present (io.swagger.v3.oas.annotations used in controllers)</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Containerization</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">docker-compose.yml with a postgres service (container_name: postgres, ports mapped 5332:5432)</td></tr><tr><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">Testing</td><td style="border:1px solid #444;padding:6px;vertical-align:top;text-align:left;white-space:pre-wrap;word-break:break-word">spring-boot-starter-test (pom.xml) and a test class detected (src/test/java/com/amigoscode/ApplicationTests.java)</td></tr></tbody></table>
3. Functional Scope

- Exposes a root GET endpoint that returns a plain text greeting: "Hello World Spring Boot".
- Provides CRUD operations for a SoftwareEngineer resource:
  - GET /api/v1/software-engineers — list all engineers.
  - GET /api/v1/software-engineers/{id} — retrieve a single engineer by id.
  - POST /api/v1/software-engineers — create a new engineer; creation triggers an AI-based enrichment step to set a learningPathRecommendation on the entity prior to save.
  - PUT /api/v1/software-engineers/{id} — update name and techStack of an existing engineer.
  - DELETE /api/v1/software-engineers/{id} — delete an engineer by id.
- AI enrichment: when inserting a new SoftwareEngineer, the service builds a textual prompt from the entity's name and techStack and calls AiService.chat(...) to obtain and persist a learning-path recommendation.

4. Application Structure and Layer Responsibilities

- Package root: com.amigoscode
  - Application.java
    - Bootstraps Spring Boot and defines the root GET endpoint.
    - Contains OpenAPI annotations for the root endpoint.
  - SoftwareEngineerController
    - HTTP entry points for SoftwareEngineer CRUD operations (mapped to /api/v1/software-engineers).
    - Delegates behavior to SoftwareEngineerService.
  - SoftwareEngineerService
    - Implements business logic for CRUD operations and AI enrichment during insert.
    - Uses SoftwareEngineerRepository for persistence and AiService for AI interactions.
  - AiService
    - Wraps a ChatClient.Builder to build a ChatClient and expose a chat(prompt) method returning response content.
  - SoftwareEngineer (entity)
    - JPA entity representing persisted data.
  - SoftwareEngineerRepository
    - Spring Data JPA repository interface extending JpaRepository<SoftwareEngineer, Integer>.

Responsibilities summary:
- Controllers: map HTTP requests to service calls; no direct persistence logic.
- Services: coordinate repository and external AI client usage; perform entity enrichment.
- Repository: data access via Spring Data JPA implementation provided at runtime.
- Entity: JPA-mapped domain model.

5. API and Entry Points

Detected HTTP endpoints:

- GET /
  - Controller: Application.java
  - Returns: plain text greeting ("Hello World Spring Boot")
  - OpenAPI metadata present via annotations.

- GET /api/v1/software-engineers
  - Controller: SoftwareEngineerController
  - Returns: List<SoftwareEngineer>

- GET /api/v1/software-engineers/{id}
  - Controller: SoftwareEngineerController
  - Returns: SoftwareEngineer (or throws IllegalStateException when not found as implemented in service)

- POST /api/v1/software-engineers
  - Controller: SoftwareEngineerController
  - Request body: SoftwareEngineer (entity is used as request model)
  - Behavior: service enriches the entity via AiService then saves it.

- PUT /api/v1/software-engineers/{id}
  - Controller: SoftwareEngineerController
  - Request body: SoftwareEngineer (used to update name and techStack)

- DELETE /api/v1/software-engineers/{id}
  - Controller: SoftwareEngineerController
  - Behavior: deletes entity if exists; otherwise service throws IllegalStateException.

Notes:
- Controllers use OpenAPI annotations (operation and response metadata).
- No separate DTO/contract classes were detected; controllers accept and return the JPA entity type directly.

6. Domain and Data Model

Entity: SoftwareEngineer (com.amigoscode.SoftwareEngineer)
- Annotations: @Entity, @Id, @GeneratedValue(strategy = GenerationType.IDENTITY)
- Fields:
  - Integer id
  - String name
  - String techStack
  - String learningPathRecommendation (annotated @Column(columnDefinition = "TEXT"))
- Constructors: no-arg constructor and all-args constructor.
- Accessors: standard getters and setters for all fields.
- equals and hashCode implemented based on id, name, techStack, learningPathRecommendation.

No other domain entities were detected.

7. Persistence and Data Access

- Repository: SoftwareEngineerRepository extends JpaRepository<SoftwareEngineer, Integer>. No custom query methods are declared.
- JPA / Hibernate configuration (application.properties):
  - spring.datasource.url=jdbc:postgresql://localhost:5332/amigos
  - spring.datasource.username=amigoscode
  - spring.datasource.password=password
  - spring.datasource.driver-class-name=org.postgresql.Driver
  - spring.jpa.hibernate.ddl-auto=create-drop
  - spring.jpa.properties.hibernate.format_sql=true
  - spring.jpa.show-sql=true
- Database provisioning: docker-compose.yml defines a postgres service mapped to host port 5332 and uses environment variables POSTGRES_USER and POSTGRES_PASSWORD aligned with application.properties values.
- Persistence behavior: Hibernate is configured to create-drop schema at runtime (ddl-auto=create-drop).

8. Security Architecture

- No explicit Spring Security configuration or dependencies were detected.
- No security annotations (e.g., @PreAuthorize) or filter configuration classes were found.
- application.properties does not include security-related settings.
- Neutral statement: No explicit evidence of authentication or authorization mechanisms was found in the analyzed source code.

9. External Integrations and Communication Points

- Spring AI / OpenAI:
  - Dependency: org.springframework.ai:spring-ai-openai-spring-boot-starter present in pom.xml.
  - AiService uses org.springframework.ai.chat.client.ChatClient.Builder to build a ChatClient and calls chatClient.prompt(...).call().content().
  - application.properties references spring.ai.openai.api-key=${OPEN_AI_KEY} — indicating the API key is expected via environment variable OPEN_AI_KEY at runtime.
- No other external HTTP clients, message brokers, or integrations were detected.
- Neutral statement: No other external integration components were found in the source code.

10. Configuration and Runtime Considerations

- application.properties (src/main/resources/application.properties) contains:
  - spring.application.name=spring-boot
  - Datasource and JPA properties (see section 7).
  - spring.ai.openai.api-key set to ${OPEN_AI_KEY} (environment variable substitution).
- docker-compose.yml:
  - Defines a postgres service using image postgres:latest with environment variables POSTGRES_USER=amigoscode and POSTGRES_PASSWORD=password.
  - Ports: "5332:5432" — the application datasource URL points at localhost:5332.
- Build and packaging:
  - Maven build with spring-boot-maven-plugin configured in pom.xml.
  - No explicit packaging element detected in pom.xml (packaging not detected).
- Runtime assumptions explicitly supported by code:
  - The application expects a PostgreSQL database reachable at jdbc:postgresql://localhost:5332/amigos using the configured credentials.
  - The AI key is expected via environment variable OPEN_AI_KEY.

11. Observability, Testing and Delivery Evidence

- Tests:
  - Test directory src/test/java exists.
  - One test file detected: com/amigoscode/ApplicationTests.java.
  - Dependency spring-boot-starter-test is declared in pom.xml (scope test).
- Logging/metrics/actuator:
  - No evidence of Spring Boot Actuator or explicit metrics/monitoring libraries in the analyzed artifacts.
- CI/CD:
  - No CI/CD configuration files (e.g., GitHub Actions, GitLab CI, Jenkinsfiles) were detected.

12. Architectural Patterns and Implementation Characteristics

- Layered architecture: explicit separation of Controller → Service → Repository.
- Repository pattern: Spring Data JPA repository interface extending JpaRepository.
- Service encapsulation: AiService wraps a ChatClient; SoftwareEngineerService orchestrates repository persistence and AI enrichment logic.
- DTO pattern: No DTOs or separate transport models detected; controllers use entity classes for request/response.
- OpenAPI metadata: OpenAPI annotations are used on controller methods and the root endpoint for API documentation metadata.

13. Risks, Constraints and Technical Notes

- Database schema lifecycle:
  - spring.jpa.hibernate.ddl-auto=create-drop will drop schema on shutdown; this is suitable for development but will cause data loss in production-like environments.
- Credentials in source configuration:
  - application.properties contains cleartext database username and password values; these are present in the repository.
- AI integration runtime dependency:
  - AiService depends on ChatClient.Builder and an environment variable OPEN_AI_KEY. If the API key is not provided at runtime, the AI integration will fail or throw configuration-related errors.
- Error handling:
  - The service layer throws IllegalStateException when entities are not found; no global exception handling or translated HTTP responses were detected.
- Security:
  - No authentication or authorization mechanisms are present; endpoints are unprotected based on available evidence.
- Single-node/developer-focused configuration:
  - docker-compose provides only a database service; there is no evidence of containerized application deployment or orchestration for the application itself.

14. Recommendations

The following are suggestions for improving the current implementation. These are recommended actions and are not present in the analyzed source code.

- Externalize sensitive configuration:
  - Remove plaintext credentials from application.properties; use environment variables or a secrets manager for production.
- Persistence safety:
  - Replace spring.jpa.hibernate.ddl-auto=create-drop with a safer strategy (e.g., validate, none, or explicit migration tooling such as Flyway/Liquibase) for non-development environments.
- Error handling and API responses:
  - Add a global exception handler (e.g., @ControllerAdvice) to translate IllegalStateException and other exceptions into appropriate HTTP status codes and structured error responses.
- Input validation:
  - Add validation annotations and request models (DTOs) to validate incoming requests before persisting entities.
- Security:
  - Introduce authentication and authorization (Spring Security) to protect endpoints that modify data.
- Observability:
  - Add metrics and health endpoints (Spring Boot Actuator) and structured logging to support monitoring.
- Tests and CI:
  - Expand unit and integration tests; add CI pipeline configuration to automate build and test execution.
- API contracts:
  - Consider separating entity classes from external API contracts (DTOs) to avoid accidental persistence-layer exposure.

15. Conclusion

This Spring Boot application implements a simple REST API for managing a SoftwareEngineer entity with persistence via Spring Data JPA to PostgreSQL and an AI enrichment step using Spring AI's OpenAI starter. The codebase demonstrates a clear controller→service→repository layering and includes OpenAPI annotations for endpoint metadata. Operational configuration is present for a local PostgreSQL instance via docker-compose and application.properties. The analyzed sources show areas that require attention for production readiness, including credentials management, schema lifecycle configuration, error handling, and absence of security and observability frameworks.


