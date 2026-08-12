# 👗 Online Clothing Store — Spring Boot REST API

A fully working Spring Boot REST API for an online clothing store. Uses H2 in-memory DB, no setup required — just run.

## 🚀 Quick Start

```bash
./mvnw spring-boot:run
```
Or:
```bash
mvn spring-boot:run
```

Server starts on **http://localhost:8080**

H2 Console (dev DB browser): **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:clothingdb`
- Username: `sa`, Password: (empty)

---

## 📦 API Endpoints

### Products — `/api/products`

| Method | Endpoint                        | Description               |
|--------|---------------------------------|---------------------------|
| GET    | /api/products                   | Get all active products   |
| GET    | /api/products/{id}              | Get product by ID         |
| GET    | /api/products/search?keyword=   | Search products           |
| GET    | /api/products/category/{cat}    | Filter by category        |
| GET    | /api/products/filter            | Multi-filter (see below)  |
| GET    | /api/products/low-stock?threshold=10 | Low stock alert     |
| POST   | /api/products                   | Create product            |
| PUT    | /api/products/{id}              | Update product            |
| DELETE | /api/products/{id}              | Soft-delete product       |

**Filter params:** `category`, `type`, `brand`, `minPrice`, `maxPrice`
Example: `GET /api/products/filter?category=Women&maxPrice=50`

---

### Orders — `/api/orders`

| Method | Endpoint                        | Description               |
|--------|---------------------------------|---------------------------|
| POST   | /api/orders                     | Place a new order         |
| GET    | /api/orders                     | Get all orders            |
| GET    | /api/orders/{id}                | Get order by ID           |
| GET    | /api/orders/customer?email=     | Orders by customer email  |
| GET    | /api/orders/status/{status}     | Orders by status          |
| PATCH  | /api/orders/{id}/status         | Update order status       |
| POST   | /api/orders/{id}/cancel         | Cancel order              |

**Order statuses:** `PENDING`, `CONFIRMED`, `SHIPPED`, `DELIVERED`, `CANCELLED`

---

### Cart — `/api/cart`

| Method | Endpoint                              | Description            |
|--------|---------------------------------------|------------------------|
| GET    | /api/cart/{sessionId}                 | View cart              |
| POST   | /api/cart/{sessionId}                 | Add item to cart       |
| PATCH  | /api/cart/{sessionId}/items/{itemId}  | Update item quantity   |
| DELETE | /api/cart/{sessionId}/items/{itemId}  | Remove item            |
| DELETE | /api/cart/{sessionId}                 | Clear entire cart      |

---

## 📝 Sample Request Bodies

### Create Product
```json
POST /api/products
{
  "name": "Striped Polo Shirt",
  "description": "Classic striped polo",
  "price": 34.99,
  "category": "Men",
  "type": "Polo",
  "brand": "PoloPlus",
  "availableSizes": ["S", "M", "L", "XL"],
  "availableColors": ["Blue", "White"],
  "stockQuantity": 60
}
```

### Place Order
```json
POST /api/orders
{
  "customerName": "Jane Doe",
  "customerEmail": "jane@example.com",
  "shippingAddress": "123 Fashion St, Mumbai",
  "items": [
    { "productId": 1, "quantity": 2, "size": "M", "color": "White" },
    { "productId": 3, "quantity": 1, "size": "S", "color": "Pink" }
  ]
}
```

### Add to Cart
```json
POST /api/cart/session-abc123
{
  "productId": 2,
  "quantity": 1,
  "size": "32",
  "color": "Blue"
}
```

### Update Order Status
```json
PATCH /api/orders/1/status
{ "status": "CONFIRMED" }
```

---

## 🏗️ Tech Stack
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 In-Memory Database
- Lombok
- Bean Validation (Jakarta)
