# Order Service (Spring Boot Microservice)

## 📌 Project Overview

This project demonstrates the implementation of an **Order Service** using **Spring Boot Microservices**.

The service exposes REST APIs for order details and communicates with the **Customer Service** using **RestTemplate**. It retrieves customer information from another microservice and combines it with order information in a single response.

---

## 🚀 Features

* Spring Boot REST API
* Order Details API
* Inter-Service Communication
* RestTemplate Integration
* Microservices Architecture
* JSON Response
* Service-to-Service Communication

---

## 🛠 Technologies Used

* Java
* Spring Boot
* Spring Web
* RestTemplate
* Maven
* Eclipse IDE
* Git
* GitHub

---

## 📂 Project Structure

```text
src
 └── main
      ├── java
      │     └── com.aadiandjava
      │            ├── rest
      │            │      └── OrderRestController.java
      │            ├── config
      │            └── OrderServiceApplication.java
      │
      └── resources
             └── application.properties
```

---

## 🔄 Microservice Communication

```text
Client
   │
   ▼
Order Service
   │
   │ RestTemplate
   ▼
Customer Service
   │
   ▼
Customer Details
   │
   ▼
Combined Response
```

---

## 📌 REST API

| Method | Endpoint           | Description                                 |
| ------ | ------------------ | ------------------------------------------- |
| GET    | `/order/{orderId}` | Get Order Details with Customer Information |

---

## 📄 Sample Response

```json
{
  "orderId": 1,
  "name": "Laptop",
  "price": 4500.67,
  "qty": 5,
  "deliveryAddress": "Flat No. 4043, Shivam Apartment, Hadapsar, Pune 411028",
  "customer": {
    "customerId": 101,
    "customerName": "Rahul",
    "city": "Pune"
  }
}
```

---

## 📚 Concepts Covered

* Spring Boot
* REST API
* RestTemplate
* Microservices
* Service-to-Service Communication
* JSON Response
* PathVariable
* ResponseEntity

---

## 📦 Dependencies

* Spring Boot Starter Web

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Start the **Customer Service** on port **8080**.
5. Run the **Order Service**.
6. Open Postman or Browser.
7. Call:

```http
GET http://localhost:<order-service-port>/order/1
```

8. The Order Service will fetch customer details from the Customer Service and return a combined response.

---

## 👩‍💻 Author

**Monali Babasaheb Palve**
