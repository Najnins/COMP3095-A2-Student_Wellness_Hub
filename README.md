
# COMP3095-Assignment2-wellness-hub
# Student Wellness Hub – Secure Microservices Platform

This project demonstrates a secure, event-driven microservices architecture using:

-Spring Cloud Gateway

-Keycloak Authentication & Role-Based Authorization

-Kafka + Schema Registry for Async Messaging

-Resilience4J Circuit Breaker for Fault Tolerance

-PostgreSQL, MongoDB, Redis

-Docker & Docker Compose


## PART 1 – Secure API Gateway & Authentication

Objective

Secure all service access and enforce role-based authorization using Keycloak + API Gateway.

Keycloak Integration

Realm: student-wellness

Roles:

student

staff

Role Restrictions

Role	Permissions
student	Create goals, Register for wellness events
staff	Create, Update, Delete wellness resources


## PART 2 – Kafka + Schema Registry (Event-Driven Architecture)

Objective

Enable asynchronous communication between microservices using Kafka & Schema Registry.


Docker Services

Zookeeper

Kafka

Schema Registry

MongoDB

PostgreSQL (event + wellness)

Redis

Keycloak


## PART 3 – Circuit Breaker with Resilience4J

Objective

Introduce fault tolerance and graceful degradation.
