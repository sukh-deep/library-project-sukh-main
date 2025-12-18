# Smart Library Management System

A REST API backend for Library Management built with **Spring Boot** and **MongoDB**.

## Technology Stack
- Java 21
- Spring Boot 3.2.5
- MongoDB (Cloud Database)
- Maven

## Features
- Books Management (CRUD)
- Members Management (CRUD)
- Book Issue/Return Management

## How to Run

### Prerequisites
- JDK 21 installed

### Run Application
```bash
.\mvnw.cmd spring-boot:run
```

Application runs on: `http://localhost:8080`

## API Endpoints

### Books API
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get book by ID |
| POST | /api/books | Add new book |
| PUT | /api/books/{id} | Update book |
| DELETE | /api/books/{id} | Delete book |

### Members API
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/members | Get all members |
| GET | /api/members/{id} | Get member by ID |
| POST | /api/members | Add new member |
| PUT | /api/members/{id} | Update member |
| DELETE | /api/members/{id} | Delete member |

### Issues API
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/issues | Get all issues |
| GET | /api/issues/{id} | Get issue by ID |
| POST | /api/issues | Issue a book |
| PUT | /api/issues/{id}/return | Return a book |
| DELETE | /api/issues/{id} | Delete issue |

## Testing with Postman

### 1. Create a Book
- Method: POST
- URL: http://localhost:8080/api/books
- Body (JSON):
```json
{
  "title": "Java Programming",
  "author": "James Gosling",
  "isbn": "978-0-13-601722-4",
  "quantity": 5
}
```

### 2. Create a Member
- Method: POST
- URL: http://localhost:8080/api/members
- Body (JSON):
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "9876543210",
  "joinDate": "2024-01-15",
  "status": "active"
}
```

### 3. Issue a Book
- Method: POST
- URL: http://localhost:8080/api/issues
- Body (JSON):
```json
{
  "bookId": "<book-id-from-step-1>",
  "memberId": "<member-id-from-step-2>",
  "issueDate": "2024-01-20",
  "dueDate": "2024-02-20",
  "status": "issued"
}
```

### 4. Return a Book
- Method: PUT
- URL: http://localhost:8080/api/issues/{id}/return

## Project Structure
```
src/main/java/com/example/library/
├── SmartLibraryApplication.java
├── controller/
│   ├── BookController.java
│   ├── MemberController.java
│   └── IssueController.java
├── model/
│   ├── Book.java
│   ├── Member.java
│   └── Issue.java
├── dto/
├── repository/
└── exception/
```
