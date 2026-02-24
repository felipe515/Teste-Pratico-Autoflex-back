# Autoflex Practical Test - Backend

Spring Boot API for managing products, raw materials, product composition, and production suggestions based on available stock.

## Stack
- Java 17
- Spring Boot 3
- Spring Web + Spring Data JPA
- PostgreSQL

## How to run
1. Create a PostgreSQL database named `autoflex_inventory`.
2. Update credentials in `src/main/resources/application.properties` if needed.
3. Run:

```bash
mvn spring-boot:run
```

## Main endpoints
- `GET/POST/PUT/DELETE /api/products`
- `GET/POST/PUT/DELETE /api/raw-materials`
- `GET/POST/PUT/DELETE /api/product-materials`
- `GET /api/production/suggestions`

## Production suggestion rule
The endpoint `/api/production/suggestions` prioritizes products with higher value first. It simulates consuming raw material stock in that order and returns:
- which products can be produced
- how many units for each
- total production value
