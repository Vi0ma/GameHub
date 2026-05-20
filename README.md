# GameHub - Spring Boot E-Commerce Gaming Platform

GameHub is a modern and dynamic e-commerce platform developed with Spring Boot, designed specifically for selling gaming equipment, accessories, and gear (keyboards, mice, headsets, components, etc.).

This application offers a smooth user experience for customers and a comprehensive administration space for catalog management.

---

## Key Features

### Customer Space (Storefront)
- Product Catalog: Intuitive navigation through gaming equipment with filters by category.
- Cart Management: Real-time adding, quantity modification, and removal of items.
- Checkout Process: Complete purchasing tunnel with delivery information entry.
- Payment Simulation: Integrated payment module with transaction status validation.
- Order Confirmation: Generation of a detailed order summary and purchase validation.

### Administration Space (Back-Office)
- Admin Dashboard: Simple and secure overview to manage the shop.
- Category Management (CRUD): Add, modify, and delete product categories (e.g., Mice, Keyboards, Headsets).
- Product Management (CRUD): Add new gaming equipment with images, prices, descriptions, and stock levels, and edit existing product details.

---

## Technologies Used

- Back-End: Java 17, Spring Boot 4.0+, Spring Data JPA
- Front-End / Template Engine: Thymeleaf, HTML5, custom CSS3
- Database: MySQL
- Tools & Libraries: Maven, Lombok, Spring Boot DevTools

---

## Configuration and Installation

### Prerequisites
* Java Development Kit (JDK) version 17 or higher
* MySQL Database
* Maven (integrated via the ./mvnw wrapper)

### 1. Clone the project
```bash
git clone https://github.com/votre-pseudo/GameHub-spring-boot.git
cd GameHub-spring-boot
```

### 2. Database Configuration
1. Start your MySQL server (via WampServer, XAMPP, or locally).
2. Create a database named gamehub-db (automatic creation is also configured at application startup).
3. Open the configuration file src/main/resources/application.properties and adjust your credentials if necessary:

```properties
spring.application.name=GameHub
spring.datasource.url=jdbc:mysql://localhost:3306/gamehub-db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=your_username # Default: root
spring.datasource.password=your_password # Default: empty
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the Application
Run the following command at the project root:

* On Windows (PowerShell/CMD):
  ```bash
  ./mvnw.cmd spring-boot:run
  ```
* On Linux / macOS:
  ```bash
  chmod +x ./mvnw
  ./mvnw spring-boot:run
  ```

Once launched, the application is accessible at: http://localhost:8080

---

## Project Structure

The application follows the standard Spring Boot architecture:

```text
src/
└── main/
    ├── java/
    │   └── com/
    │       └── example/
    │           └── miniecommerce/
    │               ├── controllers/      # Web Controllers (MVC)
    │               ├── entities/         # JPA Data Entities (Products, Categories, Carts, etc.)
    │               ├── enums/            # Order/payment statuses and user roles
    │               ├── repositories/     # Database access repositories (Spring Data)
    │               ├── services/         # Business logic (Interfaces & Implementations)
    │               └── MiniEcommerceApplication.java # Application entry point
    └── resources/
        ├── static/           # Static resources (custom CSS, Razer images, etc.)
        └── templates/        # Dynamic views written in Thymeleaf
```

---
