# Question bonus: UserProfile APi 

## Project Information
- *Port*: 8080
- *Base URL*: http://localhost:8080/api/users


## API Endpoints

### 1. GET All users
*Endpoint*: GET /api/users

*Description*: Retrieves all users.

*Response*: 200 OK

*Screenshot*:
![GET All users](images/image1.png)

---

### 2. GET User by ID
*Endpoint*: GET /api/users/{id}

*Description*: Retrieves a specific user by its ID.

*Example*: GET /api/users/2

*Response*: 200 OK

*Screenshot*:
![GET User by ID](images/image2.png)

---

### 3. POST Create New user
*Endpoint*: POST /api/users

*Description*: Creates a new user .

*Response*: 200 OK (returns created user with ID)

*Screenshot*:
![POST Create User](images/image3.png)

---

### 4. PUT Update User
*Endpoint*: PUT /api/users/{id}

*Description*: Updates an existing User.

*Example*: PUT /api/books/3

*Screenshot*:
![PUT Update User](images/image4.png)

---

### 5. DELETE User
*Endpoint*: DELETE /api/users/{id}

*Description*: Deletes a user 

*Example*: DELETE /api/users/1

*Response*: "Book deleted successfully"

*Screenshot*:
![DELETE User](images/image5.png)

---

## How to Run

1. Navigate to project directory:
bash
cd questionbonus-userprofile-api


2. Run the application:
bash
.\mvnw.cmd spring-boot:run


3. Application will start on port 8081

## Testing

Use Postman or any REST client to test the endpoints at:
http://localhost:8080/api/users

## Technologies Used
- Java 21
- Spring Boot 4.0.2
- Spring Web
- Maven