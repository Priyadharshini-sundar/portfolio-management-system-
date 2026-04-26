
# Portfolio Management System (BYLD Assignment)

## Overview

This project is a **backend system for managing investment portfolios**.

It simulates real-world financial operations such as creating a portfolio, buying and selling stocks, tracking holdings, and automating investments using SIP (Systematic Investment Plan).

The project demonstrates backend development using Spring Boot with proper structure, database integration, and testing.

---

## Tech Stack

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **PostgreSQL**
* **Docker**
* **Flyway (DB Migration)**
* **Swagger / OpenAPI**
* **JUnit 5**
* **Testcontainers (Integration Testing)**

---

## How to Run the Project

### 1. Start Database (Docker)

Make sure Docker Desktop is running, then execute:

```bash
docker compose up -d
````

---

### 2. Run Application

```bash
./mvnw spring-boot:run
```

---

### 3. Open Swagger UI

Open in browser:

```text
http://localhost:8080/swagger-ui/index.html
```

You can test all APIs from here.

---

## API Endpoints

### 1. Create Portfolio

```http
POST /v1/portfolios
```

Example request:

```json
{
  "clientName": "Kaviya",
  "riskProfile": "AGGRESSIVE"
}
```

---

### 2. Get Portfolio

```http
GET /v1/portfolios/{id}
```

---

### 3. Buy Transaction

```http
POST /v1/portfolios/{id}/transactions/buy
```

---

### 4. Sell Transaction

```http
POST /v1/portfolios/{id}/transactions/sell
```
If user tries to sell more than available:

```text
409 Conflict
```

---

### 5. Get Holdings

```http
GET /v1/portfolios/{id}/holdings
```

---

### 6. Create SIP

```http
POST /v1/portfolios/{id}/sips
```

Example:

```json
{
  "symbol": "INFY",
  "amount": 5000,
  "cadence": "MONTHLY",
  "startDate": "2026-04-25"
}
```

---

## SIP (Systematic Investment Plan)

SIP allows automatic investment.

* Runs every **60 seconds**
* Automatically executes buy transactions
* Updates portfolio holdings

---

## Financial Logic

### Weighted Average Cost

```text
New Avg Cost = (Old Value + New Value) / Total Quantity
```

---

### Profit and Loss (P&L)

```text
P&L = (Sell Price - Avg Cost) × Quantity
```

---

## Testing

### Unit Tests

* Tested cost calculation
* Tested profit and loss logic

Run tests:

```bash
./mvnw test
```

---

### Integration Test (Testcontainers)

* Uses real PostgreSQL container
* Implemented in:

```text
PortfolioIntegrationTest.java
```

**Note:**
Integration test is disabled due to Docker environment limitations on Windows systems.

To enable:

```java
Remove @Disabled annotation
Ensure Docker Desktop is running
Run ./mvnw test
```

---

##  Database

Managed using **Flyway**

Tables created:

* portfolios
* holdings
* transactions
* sips

---

## API Testing

All APIs can be tested using Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Screenshots

Screenshots are available in the `/screenshots` folder.

They include:

* Swagger UI
* API responses
* Error handling (409 Conflict)
* SIP functionality

---

## Demo

A short demo video shows:

* API usage
* Buy and sell transactions
* Error handling
* SIP automation

Video link: https://drive.google.com/file/d/1luOlTZ531G7fMben_NVfsRwSOWPwefug/view?usp=drive_link

---

## Error Handling

The system prevents invalid operations.

Example:

* Selling more stocks than owned → **409 Conflict**

---

## Future Enhancements
* Real-time stock price integration
* Portfolio analytics
* Authentication and authorization
* Frontend dashboard
* Transaction history

---

## Author

**Priyadharshini S**

B.Tech Information Technology

---

# Status

✔ Fully working backend

✔ Docker setup completed

✔ APIs tested

✔ Ready for submission

---
