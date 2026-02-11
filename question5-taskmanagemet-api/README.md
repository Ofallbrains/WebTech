# Question 5: Task Management API

## Project Information
- *Port*: 8080
- *Base URL*: http://localhost:8080/api/tasks


## API Endpoints

### 1. GET All tasks
*Endpoint*: GET /api/tasks

*Description*: Retrieves all tasks .

*Response*: 200 OK

*Screenshot*:
![GET All tasks](images/image1.png)

---

### 2. GET Task by ID
*Endpoint*: GET /api/tasks/{id}

*Description*: Retrieves a specific task by its ID.

*Example*: GET /api/tasks/1

*Response*: 200 OK

*Screenshot*:
![GET task by ID](images/image2.png)

---

### 3. GET Task by completition status
*Endpoint*: GET /api/tasks/status?completed={true/false}

*Description*: Retrieves a specific task by its completition status.

*Example*: GET /api/tasks/status?completed=false

*Response*: 200 OK

*Screenshot*:
![GET task by it's completition](images/image3.png)

---
### 4. GET Task by priority
*Endpoint*: GET /api/tasks/priority/{priority}

*Description*: Retrieves a specific task by priority.

*Example*: GET /api/tasks/priority/low

*Response*: 200 OK

*Screenshot*:
![GET task by priority](images/image4.png)

---

### 5. POST Create New Task
*Endpoint*: POST /api/tasks

*Description*: Creates a new task.

*Response*: 200 OK (returns created task with ID)

*Screenshot*:
![POST Create task](images/image5.png)

---

### 4. PUT Update Task
*Endpoint*: PUT /api/task/{taskId}

*Description*: Updates an existing task.

*Example*: PUT /api/books/1


*Screenshot*:
![PUT Update task](images/image6.png)

---

### 7. PATCH Update Task
*Endpoint*: PATCH /api/task/{taskId}/complete

*Description*: Mark task as completed.

*Example*: PATCH /api/books/1/complete


*Screenshot*:
![PATCH Mark task](images/image7.png)

---

### 8. DELETE Task
*Endpoint*: DELETE /api/task/{id}

*Description*: Deletes a task

*Example*: DELETE /api/task/2

*Response*: "Task deleted successfully"

*Screenshot*:
![DELETE Task](images/image8.png)

---

## How to Run

1. Navigate to project directory:
bash
cd question5-taskmanagement-api


2. Run the application:
bash
.\mvnw.cmd spring-boot:run


3. Application will start on port 8081

## Testing

Use Postman or any REST client to test the endpoints at:
http://localhost:8080/api/tasks

## Technologies Used
- Java 21
- Spring Boot 4.0.2
- Spring Web
- Maven