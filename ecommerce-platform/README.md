# 🛒 E-Commerce Backend System (Spring Boot)

## 📌 Overview

This project is a **backend system for an e-commerce application** built using Spring Boot.
It provides secure REST APIs for user authentication, product management, cart operations, order processing, and online payments.

---

## 🚀 Tech Stack

* Java
* Spring Boot
* Spring Security (JWT Authentication)
* Hibernate (JPA)
* PostgreSQL
* Stripe Payment Gateway

---

## ⚙️ Features

* 🔐 User Signup & Login with JWT Authentication
* 🛍️ Product Management APIs
* 🛒 Cart Management (Add, Remove, Clear)
* 📦 Order Processing System
* 💳 Stripe Payment Integration
* ⚠️ Global Exception Handling
* 🏗️ Layered Architecture (Controller → Service → Repository)

---

## 🔑 Authentication

* Uses **JWT (JSON Web Token)** for secure API access
* All protected APIs require:

```
Authorization: Bearer <token>
```

---

## 📡 API Endpoints

### 🔐 Auth APIs

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| POST   | /api/auth/signup | Register new user |
| POST   | /api/auth/login  | Login & get JWT   |

---

### 🛍️ Product APIs

| Method | Endpoint           | Description      |
| ------ | ------------------ | ---------------- |
| GET    | /api/products      | Get all products |
| POST   | /api/products      | Add product      |
| PUT    | /api/products/{id} | Update product   |
| DELETE | /api/products/{id} | Delete product   |

---

### 🛒 Cart APIs

| Method | Endpoint                     | Description   |
| ------ | ---------------------------- | ------------- |
| POST   | /api/cart/add                | Add to cart   |
| GET    | /api/cart                    | Get user cart |
| DELETE | /api/cart/remove/{productId} | Remove item   |
| DELETE | /api/cart/clear              | Clear cart    |

---

### 💳 Payment APIs

| Method | Endpoint              | Description           |
| ------ | --------------------- | --------------------- |
| POST   | /api/payment/checkout | Create Stripe session |
| GET    | /api/payment/success  | Payment success       |
| GET    | /api/payment/cancel   | Payment cancel        |

---

### 📦 Order APIs

| Method | Endpoint    | Description     |
| ------ | ----------- | --------------- |
| GET    | /api/orders | Get user orders |

---

## 🗄️ Database

* PostgreSQL used as the database
* Managed using Hibernate (JPA)
* Relationships:

  * User ↔ CartItem
  * User ↔ Order
  * Order ↔ Products (Many-to-Many)

---

## ⚠️ Exception Handling

* Centralized using `@RestControllerAdvice`
* Handles validation, runtime, and generic exceptions

---

## 🔧 Configuration

### application.properties

```
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

jwt.secret=your_secret_key

stripe.secret.key=your_stripe_key
```

---

## ▶️ Run the Project

```bash
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

---

## 🧪 Testing

* Use Postman to test APIs
* Add JWT token in headers for protected routes

---

## 🚧 Challenges Solved

* Implemented secure JWT authentication with filters
* Resolved Stripe payment redirect and authorization issues
* Handled cart-product mapping and stock validation

---

## 📌 Future Enhancements

* Admin dashboard
* Product search & filtering
* Order tracking system
* Frontend integration

---

## 👨‍💻 Author

Your Name

---
