# PayFlow API

## Overview
PayFlow is a simplified backend system that simulates how digital payment platforms handle transactions. It provides REST APIs to register users, manage wallet balances, and record transactions.

This project is built using Spring Boot with a layered architecture:
- Controller layer (REST APIs)
- Service layer (business logic)
- Repository layer (data access)
- Entity layer (database mapping)

## How to Run
1. Open project in IntelliJ
2. Run PayflowApplication.java
3. Access: http://localhost:8080

## H2 Database
URL: http://localhost:8080/h2-console
JDBC: jdbc:h2:mem:payflowdb

## Entities
### User
- id
- name
- upiId
- phoneNumber
- balance

### Transaction
- id
- senderUpiId
- receiverUpiId
- amount
- status

## Tables
create table users (id bigint, balance double, name varchar, phone_number varchar, upi_id varchar);
create table transactions (id bigint, amount double, receiver_upi_id varchar, sender_upi_id varchar, status varchar);

## Repository
Derived Query: findByUpiId
SQL: SELECT * FROM users WHERE upi_id = ?

## APIs
POST /users
GET /users
GET /users/{id}
GET /users/upi/{upiId}
POST /transactions
GET /users/rich/{amount}

## Concepts
- @RequestBody: Maps JSON to Java object
- @PathVariable: Extracts value from URL

## Query Comparison
- Derived: Simple
- JPQL: Flexible
- Native: Database dependent

## Screenshots
![img.png](img.png)
GET ALL USERS
![img_1.png](img_1.png)
GET BY UPI
![img_2.png](img_2.png)
Additional:
![img_3.png](img_3.png)
![img_4.png](img_4.png)

## Conclusion
This project demonstrates REST API design, Spring Boot usage, and database integration.