# Student Management REST API

A Spring Boot REST API application for managing student records with header-based authentication.

## Features

- Create and add student records
- Fetch students by class
- Fetch students by class and section
- Update student records by class and section
- Delete student records by class and section
- Header-based authentication for all API endpoints
- Persistent JSON file storage - data survives application restarts

## Authentication

All API endpoints require authentication headers with username and password.

### Credentials Configuration

Authentication credentials can be configured via environment variables:
- `AUTH_USERNAME` - Sets the valid username (default: admin)
- `AUTH_PASSWORD` - Sets the valid password (default: password123)

**Important**: For production use, always set custom credentials using environment variables instead of using the defaults.

Example request with authentication headers:
```bash
curl -H "username: admin" -H "password: password123" http://localhost:5000/api/students
```

## API Endpoints

### 1. Create Student
**POST** `/api/students`

Creates a new student record.

**Headers:**
- username: admin
- password: password123

**Request Body:**
```json
{
  "name": "John Doe",
  "age": 16,
  "studentClass": "10",
  "section": "A"
}
```

**Response:**
```json
{
  "message": "Student created successfully",
  "student": {
    "id": "STU0001",
    "name": "John Doe",
    "age": 16,
    "studentClass": "10",
    "section": "A"
  }
}
```

### 2. Get Students by Class
**GET** `/api/students/class/{className}`

Retrieves all students in a specific class.

**Headers:**
- username: admin
- password: password123

**Example:**
```bash
GET /api/students/class/10
```

**Response:**
```json
{
  "class": "10",
  "count": 2,
  "students": [
    {
      "id": "STU0001",
      "name": "John Doe",
      "age": 16,
      "studentClass": "10",
      "section": "A"
    },
    {
      "id": "STU0002",
      "name": "Jane Smith",
      "age": 15,
      "studentClass": "10",
      "section": "B"
    }
  ]
}
```

### 3. Get Students by Class and Section
**GET** `/api/students/class/{className}/section/{section}`

Retrieves all students in a specific class and section.

**Headers:**
- username: admin
- password: password123

**Example:**
```bash
GET /api/students/class/10/section/A
```

**Response:**
```json
{
  "class": "10",
  "section": "A",
  "count": 1,
  "students": [
    {
      "id": "STU0001",
      "name": "John Doe",
      "age": 16,
      "studentClass": "10",
      "section": "A"
    }
  ]
}
```

### 4. Update Students by Class and Section
**PUT** `/api/students/class/{className}/section/{section}`

Updates all students in a specific class and section.

**Headers:**
- username: admin
- password: password123

**Request Body:**
```json
{
  "name": "Updated Name",
  "age": 17
}
```

**Response:**
```json
{
  "message": "Students updated successfully",
  "count": 1,
  "students": [
    {
      "id": "STU0001",
      "name": "Updated Name",
      "age": 17,
      "studentClass": "10",
      "section": "A"
    }
  ]
}
```

### 5. Delete Students by Class and Section
**DELETE** `/api/students/class/{className}/section/{section}`

Deletes all students in a specific class and section.

**Headers:**
- username: admin
- password: password123

**Example:**
```bash
DELETE /api/students/class/10/section/A
```

**Response:**
```json
{
  "message": "Students deleted successfully",
  "class": "10",
  "section": "A"
}
```

### 6. Get All Students
**GET** `/api/students`

Retrieves all students in the system.

**Headers:**
- username: admin
- password: password123

**Response:**
```json
{
  "count": 3,
  "students": [...]
}
```

## Testing with cURL

### Create a Student
```bash
curl -X POST http://localhost:5000/api/students \
  -H "Content-Type: application/json" \
  -H "username: admin" \
  -H "password: password123" \
  -d '{
    "name": "John Doe",
    "age": 16,
    "studentClass": "10",
    "section": "A"
  }'
```

### Get Students by Class
```bash
curl http://localhost:5000/api/students/class/10 \
  -H "username: admin" \
  -H "password: password123"
```

### Get Students by Class and Section
```bash
curl http://localhost:5000/api/students/class/10/section/A \
  -H "username: admin" \
  -H "password: password123"
```

### Update Students
```bash
curl -X PUT http://localhost:5000/api/students/class/10/section/A \
  -H "Content-Type: application/json" \
  -H "username: admin" \
  -H "password: password123" \
  -d '{
    "name": "Updated Name",
    "age": 17
  }'
```

### Delete Students
```bash
curl -X DELETE http://localhost:5000/api/students/class/10/section/A \
  -H "username: admin" \
  -H "password: password123"
```

## Technology Stack

- **Java 17+** (GraalVM)
- **Spring Boot 3.1.5**
- **Maven** for dependency management
- **Data Storage**: ConcurrentHashMap with thread-safe AtomicInteger for ID generation
- **Persistence**: JSON file storage using Jackson ObjectMapper (students-data.json)
- **Auto-load**: Data automatically loads from JSON file on application startup

## Running the Application

The application runs on port 5000 by default.

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:5000`

### Setting Custom Credentials

To use custom authentication credentials, set environment variables before running:

```bash
export AUTH_USERNAME=your_username
export AUTH_PASSWORD=your_secure_password
mvn spring-boot:run
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── studentmanagement/
│   │           ├── StudentManagementApplication.java
│   │           ├── controller/
│   │           │   └── StudentController.java
│   │           ├── model/
│   │           │   └── Student.java
│   │           ├── service/
│   │           │   └── StudentService.java
│   │           └── filter/
│   │               └── AuthenticationFilter.java
│   └── resources/
│       └── application.properties
```

## Data Persistence

Student data is automatically saved to `students-data.json` in the project root directory:
- **Automatic Save**: Data is saved to file after every create, update, or delete operation
- **Automatic Load**: Data is loaded from file when the application starts
- **Format**: Pretty-printed JSON for easy readability and manual editing if needed
- **ID Counter**: The ID counter is restored from the highest existing ID on startup

### Example JSON File
```json
[ {
  "id" : "STU0001",
  "name" : "Alice Johnson",
  "age" : 15,
  "studentClass" : "9",
  "section" : "A"
}, {
  "id" : "STU0002",
  "name" : "Bob Smith",
  "age" : 16,
  "studentClass" : "10",
  "section" : "B"
} ]
```

**Note**: If the JSON file doesn't exist, the application will start with an empty database and create the file on the first student creation.

## Error Responses

### Missing Authentication
```json
{
  "error": "Missing authentication headers. Please provide 'username' and 'password' headers."
}
```

### Invalid Credentials
```json
{
  "error": "Invalid credentials. Authentication failed."
}
```

### Validation Errors
```json
{
  "error": "Student name is required"
}
```

### Not Found
```json
{
  "error": "No students found for the given class and section"
}
```
