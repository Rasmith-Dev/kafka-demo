# demoKafka - Spring Boot Kafka Project

This is a Spring Boot application demonstrating how to integrate Apache Kafka with a REST API for publishing and consuming messages.

The project supports:
- Plain text messaging
- JSON-based object messaging using Spring Kafka and Jackson

---

## 🚀 Features

- Kafka Producer – Sends messages to Kafka topics
- Kafka Consumer – Listens using `@KafkaListener`
- JSON Serialization/Deserialization
- REST API integration with Kafka
- Separate endpoints for String and JSON messages

---

## 🛠 Prerequisites

- Java 17
- Apache Kafka running on `localhost:9092`
- Maven 3+

---

## ⚙️ Kafka Setup (Local - KRaft Mode)

Start Kafka:

```bash
bin/kafka-server-start.sh config/server.properties
```

Verify broker:

```bash
bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```

---

## 📦 Build & Run

### 1️⃣ Clone the repository

```bash
git clone <repository-url>
cd demoKafka
```

### 2️⃣ Build the project

```bash
./mvnw clean install
```

### 3️⃣ Run the application

```bash
./mvnw spring-boot:run
```

Application runs on:

```
http://localhost:8080
```

---

## 🌐 API Endpoints

### 1️⃣ Publish Plain Text Message

- **Method:** GET
- **URL:** `/api/v1/kafka/publish`
- **Query Param:** `message`

Example:

```
http://localhost:8080/api/v1/kafka/publish?message=HelloKafka
```

---

### 2️⃣ Publish JSON Message

- **Method:** POST
- **URL:** `/api/v1/kafka/publishJson`
- **Content-Type:** application/json

Example Body:

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe"
}
```

Example URL:

```
http://localhost:8080/api/v1/kafka/publishJson
```

---

## 🧾 View Messages in Kafka Console

For String topic:

```bash
bin/kafka-console-consumer.sh --topic firstTopic --from-beginning --bootstrap-server localhost:9092
```

For JSON topic:

```bash
bin/kafka-console-consumer.sh --topic jsonTopic --from-beginning --bootstrap-server localhost:9092
```

Example Output:

```json
{"id":1,"firstName":"John","lastName":"Doe"}
```

---

## ⚙️ Kafka Configuration (application.properties)

```properties
spring.kafka.bootstrap-servers=localhost:9092

# Consumer
spring.kafka.consumer.group-id=myGroup
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer
spring.kafka.consumer.properties.spring.json.trusted.packages=com.example.kafka2603.demo

# Producer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer
```

---

## 🧠 Application Flow

Client → REST Controller → Kafka Producer → Kafka Broker → Kafka Consumer

---

## 📌 Concepts Covered

- Kafka local setup (KRaft mode)
- Topic creation and consumption
- JSON serialization in Spring Kafka
- REST + Kafka integration
- Consumer groups and offsets (basic)

---