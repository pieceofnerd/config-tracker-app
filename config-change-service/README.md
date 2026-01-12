# Config Change Service

## Introduction

The Config Change Service is a vital Spring Boot application designed to meticulously track and manage all configuration alterations within the system. It offers a comprehensive RESTful API for the creation, retrieval, and querying of configuration changes. Furthermore, this service is equipped to dispatch notifications to a dedicated notification service when critical configuration changes are detected, ensuring robust oversight and communication.

## Features

*   **Configuration Tracking:** Accurately records and persists all configuration modifications to a robust database backend.
*   **RESTful API:** Provides a well-defined set of endpoints to programmatically interact with configuration change data, enabling seamless integration.
*   **Critical Change Notifications:** Automatically triggers notifications to an external service upon identifying changes marked as critical, enhancing system resilience and awareness.
*   **Health Monitoring:** Exposes a standard `/actuator/health` endpoint, offering real-time operational status and health diagnostics for easy monitoring.
*   **Application Metrics:** Delivers extensive application metrics via the `/actuator/metrics` endpoint, crucial for performance analysis and system optimization.
*   **Distributed Tracing:** Implements advanced distributed tracing using correlation IDs, facilitating end-to-end request visibility and simplified debugging across microservices.

## Getting Started

### Prerequisites

To successfully build and execute this service, ensure you have:

*   **Java 17** (or a compatible JDK version)

### Building the Application

Navigate to the root of the `config-change-service` directory and execute the following Gradle command:

```bash
./gradlew build
```

This command will compile the source code, run any defined tests, and package the application into an executable JAR file.

### Running the Application

Once the build is complete, you can launch the service using the generated JAR:

```bash
java -jar build/libs/config-change-service-0.0.1-SNAPSHOT.jar
```

By default, the service will become operational and accessible at `http://localhost:8080`.

## API Endpoints

### `POST /api/config-changes`

**Description:** Creates a new configuration change record in the system.

**Request Body Example (`application/json`):**

```json
{
  "configId": "unique-config-id-123",
  "configName": "CREDIT_LIMIT",
  "changeType": "UPDATE",
  "oldValue": "10",
  "newValue": "20",
  "description": "Credit limit was increased to 20$",
  "changedBy": "admin"
}
```

**Expected Response:**

*   **`201 Created`**: Returns the newly created `ConfigChangeDTO` if successful.

### `GET /api/config-changes`

**Description:** Retrieves a list of configuration change records. Supports optional filtering based on various criteria.

**Query Parameters:**

*   `start` (Optional): Start date/time for filtering changes.
*   `end` (Optional): End date/time for filtering changes.
*   `configName` (Optional): Filter by configuration name.
*   `changeType` (Optional): Filter by change type (e.g., `UPDATE`, `CREATE`, `DELETE`).

**Expected Response:**

*   **`200 OK`**: Returns a list of `ConfigChangeDTO` objects.

### `GET /api/config-changes/{id}`

**Description:** Retrieves a single configuration change record by its unique identifier.

**Path Parameters:**

*   `id` (Required): The UUID of the configuration change.

**Expected Response:**

*   **`200 OK`**: Returns the `ConfigChangeDTO` for the specified ID.
*   **`404 Not Found`**: If no configuration change with the given ID exists.

## Configuration

The operational parameters of the service can be adjusted via the `src/main/resources/application.properties` file. Key configurable properties include:

*   `spring.application.name`: A logical identifier for this application, crucial for tracing and monitoring.
*   `spring.datasource.*`: Comprehensive settings for connecting to the underlying database (e.g., URL, username, password).
*   `spring.h2.console.enabled`: Enables or disables the H2 database console for development purposes.
*   `spring.jpa.hibernate.ddl-auto`: Controls the DDL generation strategy for Hibernate (e.g., `update`, `none`).
*   `notification.service.url`: The base URL for the external Notification Service, used for dispatching critical change alerts.
*   `management.endpoints.web.exposure.include`: Specifies which Spring Boot Actuator endpoints are exposed (e.g., `health`, `info`, `metrics`).
*   `management.tracing.enabled`: A boolean flag to activate or deactivate distributed tracing functionality.
*   `management.tracing.sampling.probability`: Defines the sampling rate (0.0 to 1.0) for traces to be sent to the tracing system.
*   `resilience4j.retry.instances.notification-service.*`: Configuration for the Resilience4j retry mechanism applied to calls to the notification service, including `max-attempts` and `wait-duration`.
*   `logging.level.*`: Fine-grained control over logging levels for different packages.
*   `logging.pattern.console`: Custom log format that incorporates trace and span IDs for enhanced debugging and request correlation.

## Observability

### Health Checks

The service exposes its operational health status through the Spring Boot Actuator:
*   **Endpoint:** `http://localhost:8080/actuator/health`

### Metrics

Detailed application and system metrics, powered by Micrometer, are available at:
*   **Endpoint:** `http://localhost:8080/actuator/metrics`

### Distributed Tracing

This service is instrumented with Micrometer Tracing, utilizing Brave for context propagation and Zipkin for trace collection. It automatically injects and propagates correlation IDs (Trace ID and Span ID) into outgoing requests (e.g., to the Notification Service) and logs them, providing invaluable insights into the flow of requests across distributed systems.