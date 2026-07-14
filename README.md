# ShopSphere - Spring Boot E-Commerce Project

A complete beginner-friendly Java Full Stack project using Spring Boot, Thymeleaf, JPA and MySQL.

## Features
- User registration and login
- Session-based protected pages
- Add products to the catalog
- View and search products
- Edit and delete products
- Layered architecture: Controller → Service → ServiceImpl → Repository → Entity
- Responsive Thymeleaf UI
- Validation and friendly error messages

## Requirements
- Java 21
- MySQL 8+
- Maven (or included Maven Wrapper)

## Run
1. Start MySQL.
2. The default credentials are `root` / `root`. Change `src/main/resources/application.properties` if needed.
3. Run `mvnw.cmd spring-boot:run` on Windows or `./mvnw spring-boot:run` on Linux/macOS.
4. Open `http://localhost:8080`.

The database `EcommerceSpring` is created automatically when the MySQL user has permission.
