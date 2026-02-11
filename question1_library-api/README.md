# Question 1: Library Book Management API

## Project Information
- *Port*: 8081
- *Base URL*: http://localhost:8080/api/books

## API Endpoints

### 1. GET All Books
*Endpoint*: GET /api/books

*Description*: Retrieves all books from the library.

*Response*: 200 OK

*Screenshot*:
![GET All Books](images/image1.png)

---

### 2. GET Book by ID

*Endpoint*: GET /api/books/{id}

*Description*: Retrieves a specific book by its ID.

*Example*: GET /api/books/1

*Response*: 200 OK

*Screenshot*:

![GET Book by ID](images/image2.png)


### 3. Search books by title

*Endpoint*: GET /api/books/search?title={title}

*Description*: Searches a book by its title.

*Example*: PUT /api/books/search?title=Clean Code



*Screenshot*:
![GET search book by title](images/image3.png)

---

### 4. POST Create New Book
*Endpoint*: POST /api/books

*Description*: Creates a new book in the library.

*Request Body*:


*Response*: 200 OK (returns created book with ID)

*Screenshot*:
![POST Create Book](images/image4.png)

---


### 5. DELETE Book
*Endpoint*: DELETE /api/books/{id}

*Description*: Deletes a book from the library.

*Example*: DELETE /api/books/2

*Response*: "Book deleted successfully"

*Screenshot*:
![DELETE Book](images/image5.png)

---

## How to Run

1. Navigate to project directory:
bash
cd question1-library-api/


2. Run the application:
bash
.\mvnw.cmd spring-boot:run


3. Application will start on port 8080

## Testing

Use Postman or any REST client to test the endpoints at:
http://localhost:8080/api/books

## Technologies Used
- Java 21
- Spring Boot 4.0.2
- Spring Web
- Maven