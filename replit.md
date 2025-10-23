# Student Management API - Project Documentation

## Overview
This is a Spring Boot REST API application for managing student records. The application provides CRUD operations for student entities with header-based authentication.

**Status**: Active Development
**Created**: October 23, 2025
**Framework**: Spring Boot 3.1.5
**Language**: Java 17 (GraalVM)

## Purpose
- Manage student records with name, age, class, and section information
- Provide REST API endpoints for creating, reading, updating, and deleting student data
- Implement secure access through header-based authentication
- Store data persistently in JSON file format with automatic save/load functionality

## Project Architecture

### Technology Stack
- **Backend Framework**: Spring Boot 3.1.5
- **Build Tool**: Maven
- **Java Version**: Java 17 (GraalVM 22.3)
- **Server**: Embedded Tomcat
- **Port**: 5000
- **Data Storage**: ConcurrentHashMap (in-memory) with JSON file persistence
- **Persistence**: Jackson ObjectMapper for JSON serialization/deserialization

### Project Structure
```
student-management-api/
├── pom.xml                          # Maven configuration
├── src/
│   └── main/
│       ├── java/
│       │   └── com/studentmanagement/
│       │       ├── StudentManagementApplication.java  # Main application class
│       │       ├── controller/
│       │       │   └── StudentController.java         # REST endpoints
│       │       ├── model/
│       │       │   └── Student.java                   # Student entity
│       │       ├── service/
│       │       │   └── StudentService.java            # Business logic
│       │       └── filter/
│       │           └── AuthenticationFilter.java      # Auth filter
│       └── resources/
│           └── application.properties                 # Configuration
├── README.md                        # API documentation
└── .gitignore                       # Git ignore file
```

## Features Implemented

### 1. Student Entity
- **Fields**: id, name, age, studentClass, section
- **Auto-generated ID**: Sequential format (STU0001, STU0002, etc.)

### 2. REST API Endpoints
- `POST /api/students` - Create new student
- `GET /api/students/class/{className}` - Get students by class
- `GET /api/students/class/{className}/section/{section}` - Get students by class and section
- `PUT /api/students/class/{className}/section/{section}` - Update students
- `DELETE /api/students/class/{className}/section/{section}` - Delete students
- `GET /api/students` - Get all students

### 3. Authentication
- Header-based authentication using username and password
- Credentials configurable via environment variables (AUTH_USERNAME, AUTH_PASSWORD)
- Default credentials: username=admin, password=password123 (for development only)
- All endpoints protected by AuthenticationFilter
- Production deployments should use custom credentials via environment variables

### 4. Data Storage & Persistence
- In-memory storage using ConcurrentHashMap for thread-safe data operations
- Thread-safe ID generation using AtomicInteger
- JSON file persistence (students-data.json) for data durability
- Automatic save to file on create, update, and delete operations
- Automatic load from file on application startup using @PostConstruct
- ID counter restoration from highest existing ID to prevent duplicates

## Recent Changes
**October 23, 2025 - JSON File Persistence**
- Added JSON file persistence using Jackson ObjectMapper
- Implemented automatic save to students-data.json on all data modifications
- Added @PostConstruct method to load existing data on application startup
- Implemented ID counter restoration from highest existing student ID
- Data now survives application restarts
- Pretty-printed JSON format for human readability
- Added ReentrantReadWriteLock for thread-safe file operations
- Write lock protects both save and load operations to prevent file corruption from concurrent access

**October 23, 2025 - Security & Thread-Safety Improvements**
- Fixed thread-safety issue: Replaced int idCounter with AtomicInteger for concurrent-safe ID generation
- Enhanced security: Externalized authentication credentials to environment variables
- Updated AuthenticationFilter to use @Value injection for configurable credentials
- Updated application.properties to support AUTH_USERNAME and AUTH_PASSWORD environment variables
- Updated documentation to reflect security best practices

**October 23, 2025 - Initial Implementation**
- Initial project setup with Spring Boot
- Created Student entity model
- Implemented StudentService with CRUD operations
- Created REST controller with all required endpoints
- Added header-based authentication filter
- Configured application to run on port 5000
- Added comprehensive API documentation

## Dependencies
```xml
- spring-boot-starter-web (REST API support, includes Jackson for JSON)
- spring-boot-starter-validation (Input validation)
- spring-boot-devtools (Development tools)
```

## Data Files
- **students-data.json**: Persistent storage file for student records (auto-created)

## Configuration
- Server port: 5000
- Application name: student-management-api
- Logging level: INFO (root), DEBUG (com.studentmanagement)

## Authentication Details
All API requests must include these headers:
- `username: admin`
- `password: password123`

Requests without valid credentials receive 401 Unauthorized response.

## Future Enhancements
- Database integration (PostgreSQL/MySQL) for persistent storage
- JWT token-based authentication
- Pagination and sorting for list endpoints
- Comprehensive input validation
- Unit and integration tests
- API documentation with Swagger/OpenAPI
- Role-based access control
- Student search functionality
- Bulk operations support

## User Preferences
- Preferred Framework: Spring Boot (Java)
- Authentication: Header-based (username/password)
- Data Storage: In-memory for MVP

## Development Notes
- Application uses best-effort fallback for Spring Boot in Replit environment
- Maven downloads dependencies on first build
- Hot reload enabled via spring-boot-devtools
- All API responses return JSON format
- Error messages included in response bodies
