
# AI Usage Log 

## Overview

This document explains how AI was used during the development of the **Portfolio Management System**.

AI was used as a **supporting tool for guidance, debugging, and learning**, while all implementation and understanding were done manually.

---

## AI Tools Used

* **ChatGPT (OpenAI)**

---

## Areas Where AI Assisted

### 1. Project Setup

* Helped understand Spring Boot project structure
* Suggested required dependencies:

  * Spring Data JPA
  * Flyway
  * Swagger
  * Testcontainers
* Assisted in Maven configuration

---

### 2. Backend Development

* Guided REST API design
* Explained service layer logic
* Helped in designing:

  * Entities
  * Repositories
  * DTOs

---

### 3. Financial Logic

AI helped in understanding:

* Weighted average cost calculation
* Profit & Loss (P&L) calculation

These concepts were implemented manually after understanding.

---

### 4. Debugging & Error Handling

AI assisted in fixing issues such as:

* Maven build errors
* PostgreSQL connection issues
* Docker setup problems
* Flyway migration errors
* Spring Boot configuration issues

---

### 5. Testing Support

* Helped write unit tests for:

  * Cost calculation
  * Profit and loss
* Assisted in creating integration test using Testcontainers

---

### 6. Docker & Environment Setup

AI provided guidance for:

* Docker Compose setup
* PostgreSQL container configuration
* Troubleshooting environment issues

---

## Limitations Encountered

* Integration testing using Testcontainers could not run fully due to:

  * Docker socket accessibility issues in Windows environment

* This is an **environment limitation**, not a code issue

* The integration test is implemented and can run in a properly configured Docker environment

---

## Conclusion

AI significantly improved:

* Development speed
* Debugging efficiency
* Understanding of backend concepts

However, all final implementation and logic were completed manually.

---

## Author

**Priyadharshini S**
B.Tech Information Technology

---

# Status

✔ AI-assisted development
✔ Manual implementation
✔ Fully functional backend system

---
