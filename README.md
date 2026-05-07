# Library Management System

A comprehensive RESTful API for managing a library's operations, built with Spring Boot and MongoDB. This system allows librarians to manage books and clients, handle borrowing and returning of books, and track all transactions with detailed logging.

## 🚀 Features

### Core Functionality
- **Book Management**: Add, remove, search, and browse books
- **Client Management**: Register and manage library clients
- **Librarian Management**: Manage librarian accounts and operations
- **Borrowing System**: Issue and return books with validation
- **Transaction Logging**: Complete audit trail of all library operations
- **Search Capabilities**: Search books by title, author, or availability

### Technical Features
- RESTful API design with proper HTTP status codes
- Comprehensive error handling with custom exceptions
- Input validation using Bean Validation
- MongoDB integration with auto-indexing
- Lombok for reducing boilerplate code
- Builder pattern for entity creation

## 🛠️ Technologies Used

- **Java 21** - Latest LTS version for modern Java features
- **Spring Boot 4.0.6** - Framework for building production-ready applications
- **Spring Data MongoDB** - NoSQL database integration
- **Spring Web** - REST API development
- **Spring Validation** - Input validation
- **Lombok** - Code generation library
- **Maven** - Build and dependency management
- **JUnit** - Unit testing

## 🏗️ Architecture

The application follows a layered architecture pattern:

```
Controller Layer (REST API)
    ↓
Service Layer (Business Logic)
    ↓
Repository Layer (Data Access)
    ↓
MongoDB (Data Storage)
```

### Key Components

- **Controllers**: Handle HTTP requests and responses
- **Services**: Contain business logic and orchestrate operations
- **Repositories**: Data access layer using Spring Data MongoDB
- **Entities**: Domain models with MongoDB annotations
- **DTOs**: Data Transfer Objects for API communication
- **Exceptions**: Custom exception handling

## 📋 API Endpoints

### Books API
- `GET /api/books` - Get all books
- `GET /api/books/{id}` - Get book by ID
- `GET /api/books/search?title={title}` - Search books by title
- `GET /api/books/author?author={author}` - Search books by author
- `GET /api/books/available` - Get available books

### Clients API
- `POST /api/clients` - Register new client
- `GET /api/clients` - Get all clients
- `GET /api/clients/{id}` - Get client by ID

### Librarians API
- `POST /api/librarians` - Add new librarian
- `POST /api/librarians/{librarianId}/books` - Add new book
- `DELETE /api/librarians/{librarianId}/books/{bookId}` - Remove book
- `GET /api/librarians` - Get all librarians
- `GET /api/librarians/employee/{employeeId}` - Get librarian by employee ID
- `POST /api/librarians/{librarianId}/books/issue` - Issue book to client
- `POST /api/librarians/{librarianId}/books/return` - Return borrowed book

### Transactions API
- `GET /api/transactions` - Get all transactions
- `GET /api/transactions/type?type={type}` - Get transactions by type
- `GET /api/transactions/client/{clientId}` - Get transactions by client
- `GET /api/transactions/book/{bookId}` - Get transactions by book

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6+
- MongoDB 4.0+ running on localhost:27017

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd LibraryManagement
   ```

2. **Build the project**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

### Database Setup
The application automatically connects to MongoDB at `mongodb://localhost:27017/librarydb`. Ensure MongoDB is running and the database will be created automatically with auto-indexing enabled.

## 🛡️ Error Handling & Validation

### Custom Exceptions
- `ResourceNotFoundException` - When requested resource doesn't exist (404)
- `InvalidOperationException` - When business rules are violated (400)

### Global Exception Handler
All exceptions are caught by `GlobalExceptionHandler` and returned as structured JSON responses with appropriate HTTP status codes.

### Input Validation
- Bean Validation annotations on request DTOs
- Automatic validation of required fields, email formats, etc.
- Descriptive error messages for validation failures

## 🏆 Best Practices Implemented

### Code Quality-
- **Builder Pattern**: Used Lombok's `@Builder` for complex object creation
- **Separation of Concerns**: Clear separation between controllers, services, and repositories
- **Dependency Injection**: Constructor-based injection with `@RequiredArgsConstructor`

### API Design
- RESTful conventions with proper HTTP methods
- Consistent URL patterns and response formats

### Data Management
- DTO pattern for API responses to avoid exposing internal entities
- Transaction logging for audit trails
- MongoDB document structure optimized for queries

**Built with ❤️ using Spring Boot and MongoDB**
