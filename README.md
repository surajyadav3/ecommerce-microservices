# Spring Boot Microservices Ecosystem

This project demonstrates a standard e-commerce microservices architecture using Spring Boot, Spring Cloud, and Netflix Eureka.

## Project Structure

```text
ecommerce-microservices/
├── eureka-server/    (Service Discovery Hub)
├── api-gateway/      (Universal API routing)
├── product-service/  (Inventory & catalog management)
├── user-service/     (User profiles & authentication)
├── order-service/    (Transaction handling & Feign communication)
└── docker-compose.yml (Ecosystem orchestration)
```

## Core Architectural Components

### 1. Service Discovery (Eureka Server)
- **Role**: Serves as a registry for all services.
- **Why?**: Instead of hardcoding IP addresses, services register their name (e.g., `product-service`) and dynamically look each other up.

### 2. API Gateway (Spring Cloud Gateway)
- **Role**: The single point of entry for external clients (e.g., frontend).
- **Functionality**: It intercepts all requests on port `8080` and routes them internally using the naming registry.
  - `/products/**` → routed to an instance of `product-service`
  - `/orders/**` → routed to `order-service`

### 3. Inter-Service Communication (OpenFeign)
- **Scenario**: When an order is created, the `Order Service` needs the latest product price from the `Product Service`.
- **Implementation**: We used `@FeignClient`. Under the hood, it uses Ribbon for client-side load balancing and Eureka for service lookup.

## How to Run the Project

### Prerequisites
- Java 17 or higher
- Maven
- Docker (optional but recommended for orchestration)

### Local Development Steps
1. **Build each service**:
   ```powershell
   cd d:\JAVA\ecommerce-microservices\eureka-server; mvn clean package -DskipTests
   cd d:\JAVA\ecommerce-microservices\api-gateway; mvn clean package -DskipTests
   cd d:\JAVA\ecommerce-microservices\product-service; mvn clean package -DskipTests
   cd d:\JAVA\ecommerce-microservices\user-service; mvn clean package -DskipTests
   cd d:\JAVA\ecommerce-microservices\order-service; mvn clean package -DskipTests
   ```
2. **Run via Docker Compose**:
   ```powershell
   cd d:\JAVA\ecommerce-microservices; docker-compose up --build
   ```

## Testing the Flow

### 1. Add a Product
```bash
POST http://localhost:8080/products
{
  "name": "Sony PlayStation 5",
  "description": "Next-gen gaming console",
  "price": 499.99
}
```

### 2. Add a User
```bash
POST http://localhost:8080/users
{
  "username": "suraj_yadav",
  "email": "suraj@example.com"
}
```

### 3. Create an Order (Triggers Inter-Service Communication)
```bash
POST http://localhost:8080/orders
{
  "productId": 1,
  "userId": 1,
  "quantity": 2
}
```
*The Order Service will automatically call Product Service to fetch the price ($499.99) and calculate the total amount.*

## Key Libraries Used
- **Web**: Standard REST API components.
- **Eureka Server/Client**: For dynamic discovery.
- **OpenFeign**: Declarative REST client for inter-service calls.
- **Spring Cloud Gateway**: High-performance API Gateway built on Netty.
- **H2 & Data JPA**: In-memory database for rapid demonstration.
