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

## Author

Shekhar Molaj

LinkedIn:
https://www.linkedin.com/in/shekhar-molaj-7107ab1b2
