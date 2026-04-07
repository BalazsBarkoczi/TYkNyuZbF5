# Library Management System

This is a RESTful web service for a Library Management System built with Java 21, Spring Boot, and H2 In-Memory Database.

## Features

- **Book Management**: List all books, add new books.
- **Borrower Management**: Register borrowers, retrieve borrower details.
- **Borrowing System**: Borrow books by specifying book and borrower IDs.
- **Exception Handling**: Global error handling for consistent API responses.
- **Testing**: Unit tests for services.

## Prerequisites

- Docker

## Getting Started

### Run with Docker

   ```bash
   docker-compose up --build
   ```

### API Documentation (Swagger UI)

Interactive API documentation is available at:
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI Docs**: `http://localhost:8080/api-docs`

## API Documentation & Examples

### Borrower Endpoints

**1. Create Borrower**
- `POST /api/borrowers`
- Body:
  ```json
  {
    "name": "John Doe",
    "email": "john.doe@example.com"
  }
  ```

**2. Get Borrower Details**
- `GET /api/borrowers/{id}`

**3. List Borrowed Books by Borrower**
- `GET /api/borrowers/{id}/books`

### Book Endpoints

**1. List All Books**
- `GET /api/books`

**2. Add a Book**
- `POST /api/books`
- Body:
  ```json
  {
    "title": "Clean Code",
    "author": "Robert C. Martin"
  }
  ```

**3. Borrow a Book**
- `POST /api/books/{bookId}/borrow/{borrowerId}`

## Database (H2 Console)

The application uses an in-memory H2 database. You can access the console at:
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:libsysdb`
- **Username**: `sa`
- **Password**: `password`

## Design Decisions

- **In-Memory DB**: H2 was chosen for simplicity and ease of local setup (no external DB required).
- **DTOs**: Used to separate API layer from the Persistence layer.
- **Global Exception Handler**: Ensures that all errors (Validation, Not Found, etc.) result in a consistent JSON response format.
- **Validation**: Jakarta Validation used to ensure data integrity at the API level.

## AI Utilization

This project was developed with the assistance of an AI coding agent (Gemini CLI). 
- **How it was used**: Assisted in generating boilerplate code and help with debugging
- **Validation**: All AI-generated code was manually reviewed, compiled, and verified through tests.
