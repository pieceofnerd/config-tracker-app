# Notification Service

## Introduction

The Notification Service is a dedicated Spring Boot application designed to handle and dispatch notifications for critical events within the system. It exposes a robust REST API to receive incoming notification requests and subsequently dispatches these alerts, primarily via email. This service acts as a central hub for ensuring timely communication of important system changes.

## Features

*   **Email Dispatch:** Efficiently sends email notifications for critical configuration changes and other designated events.
*   **RESTful API:** Provides a straightforward `/notifications/critical-config-change` endpoint for external systems to trigger notifications.
*   **Health Monitoring:** Integrates Spring Boot Actuator to expose a `/actuator/health` endpoint, offering real-time insights into service operational status.
*   **Application Metrics:** Exposes detailed application metrics via `/actuator/metrics`, enabling comprehensive monitoring and performance analysis.
*   **Distributed Tracing:** Leverages Micrometer Tracing with Brave and Zipkin to propagate correlation IDs, facilitating end-to-end request tracking across interconnected services.

## Getting Started

### Prerequisites

To build and run this service, you need:

*   **Java 17** (or a compatible JDK version)

### Building the Application

Navigate to the root of the `notification-service` directory and execute the following Gradle command:

```bash
./gradlew build
```

This will compile the source code, run tests, and package the application into a JAR file.

### Running the Application

After building, you can run the service using the generated JAR file:

```bash
java -jar build/libs/notification-service-0.0.1-SNAPSHOT.jar
```

The service will start and be accessible at `http://localhost:8081` by default.

## API Endpoints

### `POST /notifications/critical-config-change`

**Description:** Triggers the dispatch of a critical configuration change notification.

**Request Body Example (`application/json`):**

```json
{
  "id": "a1b2c3d4-e5f6-7890-1234-567890abcdef",
  "configName": "APPROVAL_POLICY",
  "changeType": "UPDATE",
  "oldValue": "auto",
  "newValue": "2 managers",
  "description": "Update approval policy for 2 men strategy",
  "changedBy": "system-admin"
}
```

**Expected Response:**

*   **`204 No Content`**: If the notification request was successfully processed for dispatch.

## Configuration

The service's behavior can be customized via the `src/main/resources/application.properties` file. Key configurable properties include:

*   `server.port`: The HTTP port on which the service listens (default: `8081`).
*   `spring.application.name`: A logical name for this application instance, used in tracing and monitoring.
*   `spring.mail.host`, `spring.mail.port`, `spring.mail.username`, `spring.mail.password`: Credentials and connection details for the SMTP server used for sending emails.
*   `spring.mail.properties.mail.smtp.auth`, `spring.mail.properties.mail.smtp.starttls.enable`: Mail server authentication and TLS settings.
*   `management.endpoints.web.exposure.include`: Specifies which Actuator endpoints to expose (e.g., `health`, `metrics`).
*   `management.tracing.enabled`: A boolean flag to enable or disable distributed tracing.
*   `management.tracing.sampling.probability`: The probability (0.0 to 1.0) of requests being sampled for tracing.
*   `logging.pattern.console`: Custom log format to include trace and span IDs for better debugging and correlation.

## Observability

### Health Checks

The service provides a standard Spring Boot Actuator health endpoint:
*   **Endpoint:** `http://localhost:8081/actuator/health`

### Metrics

Various application and system metrics are exposed through:
*   **Endpoint:** `http://localhost:8081/actuator/metrics`

### Distributed Tracing

This service integrates Micrometer Tracing with Brave and Zipkin. It automatically receives and propagates correlation IDs (Trace ID and Span ID) from upstream requests, ensuring seamless tracking of operations across the microservice landscape. These IDs are also embedded in the console logs for easier debugging.
