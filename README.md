Warehouse Allocation System

📌 Overview

This project is a Spring Boot-based Warehouse Allocation System that manages product distribution across multiple warehouses. It ensures optimal allocation, prevents over-allocation, supports stock transfers, and maintains allocation history.


🚀 Features

* Warehouse CRUD (Create, Update, Activate, Deactivate)
* Soft Delete for Warehouses
* Product Allocation with automatic warehouse selection
* Stock Transfer between warehouses
* Capacity validation
* Prevent negative stock allocation
* Allocation history tracking
* Search allocations (product, warehouse, date)
* Pagination & sorting support
* Global exception handling
* Swagger API documentation


🛠 Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Lombok
* Swagger (OpenAPI)



⚙️ Setup Instructions

1. Clone the project

```bash
git clone <repo-url>
cd warehouse-allocation-system
```

2. Configure Database

Update `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/warehouse_db
    username: root
    password: your_password

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

3. Run Application

```bash
mvn spring-boot:run
```

---

📌 API Endpoints

Warehouse

* POST `/api/warehouses`
* GET `/api/warehouses`
* PUT `/api/warehouses/{id}`
* DELETE `/api/warehouses/{id}`
* PUT `/api/warehouses/{id}/status`

Allocation

* POST `/api/allocations`
* GET `/api/allocations`
* GET `/api/allocations/product/{id}`
* GET `/api/allocations/warehouse/{id}`
* GET `/api/allocations/date`

Inventory

* POST `/api/inventory`
* GET `/api/inventory`

Stock Transfer

* POST `/api/transfer`


📖 Swagger

http://localhost:8080/swagger-ui/index.html



🧪 Testing

Run:

```bash
mvn test
```


📌 Author

Shanmuga Sri Udaykiran M S
