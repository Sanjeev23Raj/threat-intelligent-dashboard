# Architecture Overview

## High Level Design
[Diagram placeholder]

The system follows a microservices architecture using Spring Boot modules within a monorepo setup, communicating via REST (and potentially Kafka/RabbitMQ in future iterations).

## Modules
1. **Ingestion Service**: Polls NVD API, normalizes data, pushes to database/queue.
2. **Risk Engine**: Listens for new CVEs, applies proprietary scoring logic.
3. **Analytics Service**: Aggregates data for easy querying by the dashboard.
4. **Gateway**: Edge service for routing and basic auth.
