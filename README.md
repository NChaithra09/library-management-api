# Library Management API

A simple REST API for managing a library's books, built with **Java 21**, **Spring Boot**,
**Spring Data JPA** and an in-memory **H2** database.

## Features

- Full CRUD for books: title, author, genre, ISBN and availability
- Layered design: Controller → Service → Repository
- Input validation with Bean Validation
- In-memory H2 database with the H2 web console for inspecting data

## Tech stack

- Java 21, Spring Boot (Web MVC, Data JPA, Validation)
- H2 database
- Maven

## API

| Method | Endpoint       | Description      |
|--------|----------------|------------------|
| GET    | `/books`       | List all books   |
| GET    | `/books/{id}`  | Get a book       |
| POST   | `/books`       | Add a book       |
| PUT    | `/books/{id}`  | Update a book    |
| DELETE | `/books/{id}`  | Delete a book    |

## Run locally

```bash
cd library-management-api
./mvnw spring-boot:run
```

- API: http://localhost:8080/books
- H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:librarydb`, user `sa`)

## Author

**N Chaithra** · [LinkedIn](https://linkedin.com/in/nchaithra03) · [GitHub](https://github.com/NChaithra09)
