
# Lab 11 - Spring Boot Actuator and Spring Boot Admin

## 1. Overview

This lab demonstrates application monitoring using
Spring Boot Actuator and Spring Boot Admin.

The implementation contains two independent Spring Boot
applications:

1. Order Service
2. Spring Boot Admin Server

## 2. Technologies

- Java 17
- Spring Boot 3.3.0
- Spring Boot Admin 3.3.2
- Spring Boot Actuator
- Spring Web
- Spring Data MongoDB
- MongoDB
- Maven
- Postman

## 3. Project Structure

lab10/
|
|-- order-service/
|   |-- pom.xml
|   |-- src/main/java/
|   |-- src/main/resources/
|
|-- admin-server/
|   |-- pom.xml
|   |-- src/main/java/
|   |-- src/main/resources/
|
|-- README.md

## 4. Order Service

The Order Service provides REST API operations
for managing customer orders.

Features:

- Create orders
- Retrieve all orders
- Retrieve orders by customer ID
- Retrieve an individual order
- Update orders
- Delete orders

MongoDB database: orderdb

Port: 8081

## 5. Spring Boot Actuator

Actuator provides production-oriented monitoring
endpoints.

Implemented endpoints:

- /actuator
- /actuator/health
- /actuator/info
- /actuator/beans
- /actuator/metrics
- /actuator/loggers

## 6. Spring Boot Admin

Spring Boot Admin provides a graphical dashboard
for monitoring Spring Boot applications.

Admin Server port: 8888

Dashboard:
http://localhost:8888

The Order Service registers itself with the Admin
Server through the Spring Boot Admin Client.

## 7. How to Run

1. Start MongoDB.
2. Start Admin Server.
3. Start Order Service.
4. Open http://localhost:8888.
5. Test REST APIs using Postman.
6. Explore Actuator monitoring endpoints.

## 8. Architecture

Postman
   |
   v
Order Service (8081)
   |
   v
MongoDB (orderdb)

Order Service
   |
   v
Spring Boot Actuator
   |
   v
Spring Boot Admin Server (8888)

## 9. Learning Outcomes

- Understand Spring Boot Actuator.
- Monitor application health.
- Inspect Spring beans.
- Monitor JVM metrics.
- Register applications with Spring Boot Admin.
- Understand centralized application monitoring.

## 10. Conclusion

This lab demonstrates how Spring Boot Actuator
and Spring Boot Admin can be used together to
monitor and manage Spring Boot applications.