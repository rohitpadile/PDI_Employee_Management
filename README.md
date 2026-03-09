# Employee Management System

A comprehensive REST API for managing employee information in an organization using **Spring Boot 3.2.3** with complete CRUD operations, pagination, sorting, validation, and global exception handling.

## Features

- ✅ **Full CRUD Operations** - Create, Read, Update, Delete employees
- ✅ **Pagination & Sorting** - Paginate and sort results by any field
- ✅ **Input Validation** - Jakarta validation with custom error messages
- ✅ **Global Exception Handling** - Centralized error management with @ControllerAdvice
- ✅ **Custom Exceptions** - ResourceNotFoundException, DuplicateEmailException, InvalidInputException
- ✅ **Filter Operations** - Filter by department, designation, salary range
- ✅ **Search Functionality** - Search employees by name
- ✅ **Soft Delete** - Deactivate employees without removing data
- ✅ **DTOs** - Data Transfer Objects for request/response handling
- ✅ **MySQL Database** - Persistent storage for production-ready applications

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Data JPA**
- **MySQL 8.0+**
- **Maven**
- **Lombok**
- **Jakarta Validation**

## Project Structure

```
src/main/java/com/employee/management/
├── EmployeeManagementApplication.java    # Main Application Class
├── controller/
│   └── EmployeeController.java          # REST API Endpoints
├── service/
│   └── EmployeeService.java             # Business Logic
├── model/
│   └── Employee.java                    # Entity with Validations
├── dto/
│   ├── EmployeeDTO.java                 # Data Transfer Object
│   └── ErrorResponse.java               # Error Response DTO
├── repository/
│   └── EmployeeRepository.java          # Data Access Layer
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── DuplicateEmailException.java
│   └── InvalidInputException.java
├── handler/
│   └── GlobalExceptionHandler.java      # Global Exception Handler
└── config/                            # Configuration classes (if any)
```

## Setup & Installation

### Prerequisites
- Java 17 or higher
- Maven 3.8.1 or higher
- MySQL Server 8.0 or higher

### Database Setup

1. **Create Database:**
   ```sql
   CREATE DATABASE employee_management;
   ```

2. **Configure Credentials:**
   Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080/api`

## API Endpoints

### 1. Create Employee
```http
POST /api/employees
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "department": "IT",
  "salary": 75000.00,
  "designation": "Senior Developer"
}
```

### 2. Get All Employees (with Pagination & Sorting)
```http
GET /api/employees?page=0&size=10&sortBy=salary&order=desc
```

### 3. Get Employee by ID
```http
GET /api/employees/1
```

### 4. Update Employee
```http
PUT /api/employees/1
Content-Type: application/json

{
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "department": "HR",
  "salary": 65000.00,
  "designation": "HR Manager"
}
```

### 5. Delete Employee
```http
DELETE /api/employees/1
```

### 6. Soft Delete (Deactivate) Employee
```http
PATCH /api/employees/1/deactivate
```

### 7. Filter by Department
```http
GET /api/employees/filter/department?department=IT&page=0&size=10&sortBy=name&order=asc
```

### 8. Filter by Designation
```http
GET /api/employees/filter/designation?designation=Manager&page=0&size=10&sortBy=salary&order=desc
```

### 9. Search by Name
```http
GET /api/employees/search?name=John&page=0&size=10&sortBy=name&order=asc
```

### 10. Filter by Salary Range
```http
GET /api/employees/filter/salary?minSalary=50000&maxSalary=80000&page=0&size=10&sortBy=salary&order=desc
```

### 11. Get Active Employees
```http
GET /api/employees/active?page=0&size=10&sortBy=name&order=asc
```

## Entity Validation Constraints

The `Employee` entity includes comprehensive validation:

- **Name**: Non-blank, 3-100 characters
- **Email**: Valid email format, unique, non-blank
- **Department**: Non-blank, 2-50 characters
- **Salary**: Greater than 0
- **Designation**: Non-blank, 2-50 characters
- **Active Status**: Boolean flag for soft delete functionality

## Exception Handling

### Global Exception Handler Features

1. **ResourceNotFoundException** (404)
   - Thrown when employee not found

2. **DuplicateEmailException** (409)
   - Thrown when email already exists

3. **InvalidInputException** (400)
   - Thrown for invalid input parameters

4. **MethodArgumentNotValidException** (400)
   - Handles validation errors with field-level error messages

5. **General Exception Handler** (500)
   - Catches all unhandled exceptions

### Example Error Response
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2024-03-06 15:30:45",
  "path": "/api/employees",
  "fieldErrors": {
    "email": "Email should be valid",
    "name": "Employee name cannot be blank"
  }
}
```

## Query Parameters

### Pagination
- `page`: Page number (0-indexed, default: 0)
- `size`: Records per page (default: 10)

### Sorting
- `sortBy`: Field name to sort by (default: id)
- `order`: Sorting order - `asc` or `desc` (default: asc)

## Sample Usage with cURL

```bash
# Create Employee
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "department": "Finance",
    "salary": 60000,
    "designation": "Financial Analyst"
  }'

# Get all employees with pagination
curl 'http://localhost:8080/api/employees?page=0&size=5&sortBy=salary&order=desc'

# Search by name
curl 'http://localhost:8080/api/employees/search?name=Alice'

# Filter by salary range
curl 'http://localhost:8080/api/employees/filter/salary?minSalary=50000&maxSalary=70000'
```

## Development

### Hot Reload
Spring Boot DevTools is included for hot reload during development.

### Database Persistence
The application uses MySQL for persistent storage. Ensure your local MySQL server is running and the database is created before starting the application.

## Future Enhancements

- Add JWT authentication and authorization
- Implement role-based access control (RBAC)
- Add unit and integration tests
- Implement caching with Redis
- Add audit logging
- Implement batch operations
- Add export to CSV/PDF functionality
- Implement async processing for large operations

## License

This project is open source and available under the MIT License.

## Support

For issues or questions, please create an issue in the repository.
