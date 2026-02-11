# Question 2: Student Registration API

## Project Information
- *Port*: 8080
- *Base URL*: http://localhost:8080/api/students


## API Endpoints

### 1. GET All Students
*Endpoint*: GET /api/students

*Description*: Retrieves all students that registered.

*Response*: 200 OK


*Screenshot*:
![GET All students](images/image1.png)

---

### 2. GET Student by ID
*Endpoint*: GET /api/students/{id}

*Description*: Retrieves a specific student by his ID.

*Example*: GET /api/students/1

*Response*: 200 OK

*Screenshot*:
![GET Student by ID](images/image2.png)

---


### 3. GET Student by his major
*Endpoint*: GET /api/students/major{major}

*Description*: Retrieves a specific student according to the major they take.

*Example*: GET /api/students/major/{major}

*Response*: 200 OK

*Screenshot*:
![GET Student by ID](images/image3.png)

---


### 4. GET filter students by their minGPA
*Endpoint*: GET /api/students/filter?gpa={minGpa}

*Description*: Retrieves a specific students according to their GPA corresponding to the minimum onr.

*Example*: GET /api/students/fitler?gpa=3.5

*Response*: 200 OK

*Screenshot*:
![GET Student by ID](images/image4.png)

---

### 5. POST Create New Student
*Endpoint*: POST /api/students

*Description*: Creates a new student in the registration.


*Response*: 200 OK (returns created book with ID)

*Screenshot*:
![POST Create Student](images/image5.png)

---

### 6. PUT Update Student information
*Endpoint*: PUT /api/students/{id}

*Description*: Updates an existing student information.

*Example*: PUT /api/students/1


*Screenshot*:
![PUT Update Book](images/image6.png)

---


## How to Run

1. Navigate to project directory:
bash
cd question2-student-api


2. Run the application:
bash
.\mvnw.cmd spring-boot:run


3. Application will start on port 8081

## Testing

Use Postman or any REST client to test the endpoints at:
http://localhost:8080/api/students

## Technologies Used
- Java 25
- Spring Boot 4.0.2
- Spring Web
- Maven