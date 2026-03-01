🛡️ SafeFeed — Distributed Content Moderation System

SafeFeed is a production-style distributed content moderation system built using Spring Boot, Apache Kafka, PostgreSQL, and Docker.
It demonstrates event-driven architecture, asynchronous processing, retry handling, Dead Letter Topics (DLT), and a human-in-the-loop moderation workflow.

📌 Problem Statement

Modern platforms process massive amounts of user-generated content.

This project simulates how large-scale systems:
1. Automatically moderate content using ML
2. Handle failures reliably
3. Route flagged content for human review
4. Maintain audit logs for compliance

System Architecture

Client → Content API → Kafka (content-created-topic)
                              ↓
                     Moderation Consumer
                              ↓
                     ML Classification
                              ↓
           SAFE | REVIEW | BLOCK decision
                              ↓
        If REVIEW → content-review-topic
                              ↓
                    Admin Review API
                              ↓
                    Approve / Reject
                              ↓
                        Audit Log

🚀 Features

✅ Event-driven architecture using Kafka
✅ Asynchronous content processing
✅ ML-based moderation classification (SAFE / REVIEW / BLOCK)
✅ Human review workflow
✅ Retry mechanism for transient failures
✅ Dead Letter Topic (DLT) handling
✅ Moderation audit logging
✅ PostgreSQL persistence
✅ Dockerized infrastructure

🧠 Tech Stack

Java 17, Spring Boot, Spring Kafka, Spring Data JPA, PostgreSQL, Apache Kafka, Docker & Docker Compose, Maven

📂 Project Structure

safe-feed/
│
├── src/main/java/
│   ├── controller/
│   ├── service/
│   ├── consumer/
│   ├── model/
│   ├── repository/
│
├── docker-compose.yml
├── pom.xml
└── README.md

⚙️ Setup & Run Locally

1️⃣ Start Infrastructure
docker-compose up -d

This starts:
PostgreSQL
Zookeeper
Kafka

2️⃣ Run Spring Boot Application
mvn spring-boot:run

Application runs at:
http://localhost:8080

🧪 API Endpoints
📌 Create Content

POST /content
Creates content and publishes event to Kafka.

📌 Get Pending Review Content
GET /admin/review

Returns content that requires manual review.

📌 Approve Content
POST /admin/review/{id}/approve

📌 Reject Content
POST /admin/review/{id}/reject

🔁 Retry & Dead Letter Topic (DLT)
* Automatic retries for transient processing failures
* After max retry attempts → event sent to DLT
* DLT handler marks content for manual review
* Ensures fault tolerance and resilience

📊 Audit Logging
Every moderation action is stored:

Content ID	Old Status	New Status	Action By	Timestamp

Provides:
* Traceability
* Compliance readiness
* Production-grade reliability

🎯 What This Project Demonstrates
* Event-driven microservice communication
* Kafka consumer design
* Fault-tolerant backend systems
* Human-in-the-loop workflow
* Distributed system thinking

🔮 Future Improvements
* Integrate real ML model for moderation
* Add role-based authentication
* Add monitoring with Prometheus & Grafana
* Deploy to Kubernetes
* Add CI/CD pipeline

👨‍💻 Author
Kedar Chinchanikar
Backend Developer | Distributed Systems Enthusiast
                        
