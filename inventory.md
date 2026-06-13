# Inventory Service - AI Context

## 📌 Overview
This is an isolated Spring Boot microservice managing product inventory. It is already linked to its own database (`inventory_db`) and runs on port `8082`.

## 🤖 Instructions for AI
Your sole task in this repository is to implement a single REST API endpoint to retrieve product data.

### Requirements:
1. **Endpoint:** `GET /api/products`
2. **Logic:** Fetch all records from the existing `products` table via JPA Repository.
3. **Response:** Return a `200 OK` status with the list of products in JSON format.

*Note: Do not modify any database connection settings or attempt to cross-connect to any other service.*