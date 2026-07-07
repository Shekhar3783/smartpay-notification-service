# SmartPay Notification Service

Kafka consumer microservice responsible for processing transaction events and sending notifications.

---

## Overview

The Notification Service consumes transaction events published by the Transaction Service through Apache Kafka. It processes the events asynchronously and triggers notifications.

---

## Features

- Kafka Consumer
- Consume Transaction Events
- Event-driven Architecture
- Asynchronous Processing
- Logging
- Exception Handling

---

## Tech Stack

- Java 21
- Spring Boot
- Apache Kafka
- Maven

---

## Kafka Flow

```
Transaction Service
        │
        ▼
transaction.created
        │
        ▼
Notification Service
        │
        ▼
Email / SMS / Push Notification
```

---

## Event Types

- transaction.created
- transaction.updated
- transaction.deleted

---

## Project Structure

```
src
 ├── consumer
 ├── service
 ├── config
 ├── dto
 └── util
```

---

## Future Enhancements

- Email Notifications
- SMS Notifications
- Push Notifications
- Retry Mechanism
- Dead Letter Queue
- Notification Templates

---

### What happens
1. Post a transaction to Transaction Service
2. Kafka event fires automatically
3. Notification Service receives the event
4. Alert saved to DB

## How to Run Locally

### Prerequisites
- Java 21
- Maven 3.9+
- docker-compose running from transaction-service repo

### Step 1 — Start Infrastructure (if not already running)
cd smartpay-transaction-service
docker-compose up -d

### Step 2 — Run Notification Service
cd smartpay-notification-service
mvn spring-boot:run


## Author

Shekhar Molaj

LinkedIn:
https://www.linkedin.com/in/shekhar-molaj-7107ab1b2
