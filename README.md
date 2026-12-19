# RetailCore – Commerce Backend Platform

RetailCore is a Spring Boot-based e-commerce backend application that provides REST APIs for managing products and categories.

## Features

- Category management (CRUD operations)
- Product management (CRUD operations)
- Product-to-category relationship using JPA
- RESTful API architecture
- Centralized service and repository layers
- H2 in-memory database integration

## Tech Stack

- **Language:** Java
- **Backend:** Spring Boot
- **Database:** H2
- **ORM:** Hibernate / Spring Data JPA
- **Build Tool:** Maven
- **API Testing:** Postman

## Project Structure

```text
src/main/java/com/ecommerce/sb_ecom/
├── controller/
│   ├── CategoryController.java
│   └── ProductController.java
├── model/
│   ├── Category.java
│   └── Product.java
├── Repositories/
├── service/
└── SbEcomApplication.java
```

## API Endpoints

### Category APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/public/categories` | Create category |
| GET | `/api/public/categories` | Get all categories |
| PUT | `/api/admin/categories/{categoryId}` | Update category |
| DELETE | `/api/admin/categories/{categoryId}` | Delete category |

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/public/categories/{categoryId}/products` | Add product to category |
| GET | `/api/public/products` | Get all products |
| GET | `/api/public/products/{productId}` | Get product by ID |
| PUT | `/api/admin/products/{productId}` | Update product |
| DELETE | `/api/admin/products/{productId}` | Delete product |

## Database Relationship

A category can have multiple products, while each product belongs to one category.

The relationship is implemented using JPA `@ManyToOne` and `@JoinColumn`.

## Getting Started

### Prerequisites

- Java 24
- Maven (or use the included Maven Wrapper)
- Git

### Clone the repository

```bash
git clone https://github.com/vinaymourya24/retailcore-commerce-backend.git
cd retailcore-commerce-backend
```

### Configure the application

Create `src/main/resources/application.properties` locally and configure your H2 database settings.

### Run the application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

`http://localhost:8080`

## Future Enhancements

- DTO implementation
- Input validation and exception handling
- Spring Security and JWT authentication
- Pagination and sorting
- API documentation using Swagger
- Unit and integration testing

## Author

**Vinay Mourya**

GitHub: [vinaymourya24](https://github.com/vinaymourya24)