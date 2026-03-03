# demoKafka - Spring Boot Kafka Project

This is a Spring Boot application demonstrating how to integrate and use Apache Kafka for message processing. It includes support for both plain text and JSON message formats.

## Features

- **Kafka Producer**: Sends messages to Kafka topics.
- **Kafka Consumer**: Listens and consumes messages from Kafka topics.
- **JSON Support**: Handles complex data objects using Jackson and Spring Kafka serializers/deserializers.
- **REST Endpoints**: Simple API to trigger message publishing.

## Prerequisites

- Java 17
- Apache Kafka (running on `localhost:9092`)
- Maven

## Getting Started

1.  **Clone the repository**:
    ```bash
    git clone <repository-url>
    cd demoKafka
    ```

2.  **Configure Kafka**:
    Ensure your Kafka broker is running on `localhost:9092`. You can update the configuration in `src/main/resources/application.properties`.

3.  **Build the project**:
    ```bash
    ./mvnw clean install
    ```

4.  **Run the application**:
    ```bash
    ./mvnw spring-boot:run
    ```

## API Endpoints

### Publish Plain Text Message
- **URL**: `GET /api/v1/kafka/publish`
- **Query Parameter**: `message` (String)
- **Example**: `http://localhost:8080/api/v1/kafka/publish?message=HelloKafka`

### Publish JSON Message
- **URL**: `POST /api/v1/kafka/publishJson`
- **Body**: `User` object (JSON)
- **Example Body**:
  ```json
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe"
  }
  ```
- **Example URL**: `http://localhost:8080/api/v1/kafka/publishJson`

## Configuration

Key Kafka configurations in `application.properties`:
- `spring.kafka.consumer.bootstrap-servers`: Kafka broker address.
- `spring.kafka.consumer.group-id`: Consumer group identifier.
- `spring.kafka.consumer.auto-offset-reset`: How to handle offsets if none exist.
- `spring.kafka.consumer.value-deserializer`: JSON deserializer for User objects.
- `spring.kafka.producer.value-serializer`: JSON serializer for User objects.
