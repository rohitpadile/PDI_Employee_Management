#  Employee Management System - cURL Test Commands

All commands assume the server is running on `http://localhost:8080/api`

## Prerequisites
- Java 17+
- Maven installed
- Application running with: `mvn spring-boot:run`
- H2 Console available at: `http://localhost:8080/api/h2-console`

---

## 1. CREATE EMPLOYEES (POST)

### Create Employee 1
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "IT",
    "salary": 75000,
    "designation": "Senior Developer"
  }'
```

### Create Employee 2
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "department": "HR",
    "salary": 65000,
    "designation": "HR Manager"
  }'
```

### Create Employee 3
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Michael Johnson",
    "email": "michael.johnson@example.com",
    "department": "Finance",
    "salary": 70000,
    "designation": "Financial Analyst"
  }'
```

---

## 2. VALIDATION ERRORS (Testing Input Validation)

### Invalid Email Format
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "invalid-email",
    "department": "IT",
    "salary": 50000,
    "designation": "Developer"
  }'
```

### Name Too Short
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "ab",
    "email": "test@example.com",
    "department": "IT",
    "salary": 50000,
    "designation": "Developer"
  }'
```

### Negative Salary
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test.user@example.com",
    "department": "IT",
    "salary": -5000,
    "designation": "Developer"
  }'
```

### Missing Required Fields
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test.user@example.com"
  }'
```

---

## 3. DUPLICATE EMAIL EXCEPTION

```bash
# First create an employee
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "First User",
    "email": "duplicate@example.com",
    "department": "IT",
    "salary": 50000,
    "designation": "Developer"
  }'

# Try to create another with same email
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Second User",
    "email": "duplicate@example.com",
    "department": "IT",
    "salary": 55000,
    "designation": "Developer"
  }'
```

---

## 4. GET OPERATIONS

### Get All Employees (No Pagination)
```bash
curl http://localhost:8080/api/v1/employees
```

### Get All Employees with Default Pagination
```bash
curl "http://localhost:8080/api/v1/employees?page=0&size=10"
```

### Get All Employees Sorted by Name (Ascending)
```bash
curl "http://localhost:8080/api/v1/employees?page=0&size=10&sortBy=name&order=asc"
```

### Get All Employees Sorted by Salary (Descending)
```bash
curl "http://localhost:8080/api/v1/employees?page=0&size=10&sortBy=salary&order=desc"
```

### Get Employee by ID (e.g., ID = 1)
```bash
curl http://localhost:8080/api/v1/employees/1
```

### Get Non-existent Employee (Will throw 404)
```bash
curl http://localhost:8080/api/v1/employees/999
```

---

## 5. UPDATE OPERATIONS (PUT)

### Update Employee
```bash
curl -X PUT http://localhost:8080/api/v1/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe Updated",
    "email": "john.updated@example.com",
    "department": "IT Management",
    "salary": 85000,
    "designation": "Lead Developer",
    "isActive": true
  }'
```

### Update and Validate Constraints
```bash
curl -X PUT http://localhost:8080/api/v1/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "ab",
    "email": "john.doe@example.com",
    "department": "IT",
    "salary": 75000,
    "designation": "Senior Developer"
  }'
```

---

## 6. FILTER OPERATIONS

### Filter by Department
```bash
curl "http://localhost:8080/api/v1/employees/filter/department?department=IT&page=0&size=10&sortBy=name&order=asc"
```

### Filter by Department with Salary Sort
```bash
curl "http://localhost:8080/api/v1/employees/filter/department?department=IT&sortBy=salary&order=desc"
```

### Filter by Designation
```bash
curl "http://localhost:8080/api/v1/employees/filter/designation?designation=Senior%20Developer&page=0&size=10"
```

### Filter by Salary Range (60000 to 80000)
```bash
curl "http://localhost:8080/api/v1/employees/filter/salary?minSalary=60000&maxSalary=80000&page=0&size=10&sortBy=salary&order=asc"
```

### Filter by Salary Range (Invalid Range - will return error)
```bash
curl "http://localhost:8080/api/v1/employees/filter/salary?minSalary=80000&maxSalary=60000"
```

---

## 7. SEARCH OPERATIONS

### Search by Name (Contains "John")
```bash
curl "http://localhost:8080/api/v1/employees/search?name=John&page=0&size=10"
```

### Search by Name (Partial Match)
```bash
curl "http://localhost:8080/api/v1/employees/search?name=Doe&page=0&size=10"
```

### Search with Sorting
```bash
curl "http://localhost:8080/api/v1/employees/search?name=Smith&page=0&size=10&sortBy=salary&order=desc"
```

---

## 8. SOFT DELETE (DEACTIVATE)

### Deactivate Employee
```bash
curl -X PATCH http://localhost:8080/api/v1/employees/1/deactivate
```

### Verify Employee is Deactivated
```bash
curl http://localhost:8080/api/v1/employees/1
```

---

## 9. GET ACTIVE EMPLOYEES

### Get All Active Employees
```bash
curl "http://localhost:8080/api/v1/employees/active?page=0&size=10"
```

### Get Active Employees Sorted by Name
```bash
curl "http://localhost:8080/api/v1/employees/active?page=0&size=10&sortBy=name&order=asc"
```

---

## 10. HARD DELETE (DELETE)

### Delete Employee
```bash
curl -X DELETE http://localhost:8080/api/v1/employees/1
```

### Verify Employee is Deleted
```bash
curl http://localhost:8080/api/v1/employees/1
```

---

## 11. ADVANCED SORTING

### Sort by Multiple Conditions (using database queries)

Sort by Department and then by Salary:
```bash
curl "http://localhost:8080/api/v1/employees?page=0&size=10&sortBy=department&order=asc"
curl "http://localhost:8080/api/v1/employees?page=0&size=10&sortBy=salary&order=desc"
```

---

## Response Status Codes

| HTTP Status | Meaning | Example |
|-----------|---------|---------|
| 200 OK | Successful GET/PUT | Retrieve or update employee |
| 201 Created | Resource created | Employee created successfully |
| 204 No Content | Successful DELETE | Employee deleted |
| 400 Bad Request | Validation error | Invalid email, negative salary |
| 404 Not Found | Resource not found | Employee ID doesn't exist |
| 409 Conflict | Duplicate resource | Email already exists |
| 500 Internal Error | Server error | Unexpected error |

---

## Testing Script

For automated testing, run the provided shell script:
```bash
bash test-api.sh
```

This script will:
1. Create multiple employees
2. Test validation errors
3. Test duplicate email detection
4. Perform GET operations with pagination
5. Update employees
6. Filter by various criteria
7. Search by name
8. Soft delete and hard delete employees

---

## Tips & Tricks

### Pretty Print JSON Response
```bash
curl http://localhost:8080/api/v1/employees | jq .
```

### Show Response Headers
```bash
curl -i http://localhost:8080/api/v1/employees/1
```

### Show Verbose Output
```bash
curl -v http://localhost:8080/api/v1/employees/1
```

### Export Results to File
```bash
curl http://localhost:8080/api/v1/employees?page=0&size=100 > employees.json
```

### Test with JSON File
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d @employee.json
```

---

## Common Error Messages & Solutions

### Error: "Employee with email already exists"
- **Cause**: Trying to create/update with duplicate email
- **Solution**: Use unique email address

### Error: "Validation failed"
- **Cause**: Invalid input (short name, invalid email, negative salary)
- **Solution**: Check field constraints and correct values

### Error: "Employee not found with id: X"
- **Cause**: Trying to access non-existent employee
- **Solution**: Verify employee ID exists

### Error: "Department cannot be empty"
- **Cause**: Department parameter not provided in filter
- **Solution**: Include required query parameters

---

## Database Console

Access H2 Database Console:
```
URL: http://localhost:8080/api/h2-console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (leave empty)
```

Run SQL to view employee data:
```sql
SELECT * FROM EMPLOYEES;
SELECT COUNT(*) FROM EMPLOYEES WHERE IS_ACTIVE = true;
SELECT * FROM EMPLOYEES WHERE SALARY > 70000 ORDER BY SALARY DESC;
```
