# Question 3: Restaurant Menu API

## Project Information
- *Port*: 8080
- *Base URL*: http://localhost:8080/api/menu


## API Endpoints

### 1. GET All menu itemms
*Endpoint*: GET /api/menu

*Description*: Retrieves all menu items.

*Response*: 200 OK

*Screenshot*:
![GET All menuItems](images/image1.png)

---

### 2. GET menuItem by ID
*Endpoint*: GET /api/menu/{id}

*Description*: Retrieves a specific item by its ID.

*Example*: GET /api/menu/1

*Response*: 200 OK

*Screenshot*:
![GET item by ID](images/image2.png)

---

### 3. GET menuItem by category
*Endpoint*: GET /api/menu/category{category}

*Description*: Retrieves a menu item by its category.

*Example*: GET /api/menu/category?category=main course

*Response*: 200 OK

*Screenshot*:
![GET menuItem by category](images/image3.png)

---
### 4. GET only available items
*Endpoint*: GET /api/menu/available?available=true

*Description*: Retrieves menuItems by their availability.

*Example*: GET /api/menu/available?available=true

*Response*: 200 OK

*Screenshot*:
![GET item by availablity](images/image4.png)

---
### 5. GET menuItem by search by name
*Endpoint*: GET /api/menu/search?name={name}

*Description*: Retrieves an item name by search.

*Example*: GET /api/menu/search?name=pizza

*Response*: 200 OK

*Screenshot*:
![GET itemName by search](images/image5.png)

---

### 6. POST Create New menuItem
*Endpoint*: POST /api/menu

*Description*: Creates a new item in the menu.


*Response*: 200 OK (returns created menuItem with ID)

*Screenshot*:
![POST Create menuItem](images/image6.png)

---

### 7. PUT toogle item availability
*Endpoint*: PUT /api/menu/{id}/availability

*Description*: Updates an existing item.

*Example*: PUT /api/menu/1/availability

*Screenshot*:
![PUT Update Book](images/image7.png)

---

### 8. DELETE item
*Endpoint*: DELETE /api/menu/{id}

*Description*: Deletes an item from the limenubrary.

*Example*: DELETE /api/menu/6

*Response*: "Book deleted successfully"

*Screenshot*:
![DELETE Book](images/image8.png)

---

## How to Run

1. Navigate to project directory:
bash
cd question3-restaurant-api


2. Run the application:
bash
.\mvnw.cmd spring-boot:run


3. Application will start on port 8081

## Testing

Use Postman or any REST client to test the endpoints at:
http://localhost:8080/api/menu

## Technologies Used
- Java 21
- Spring Boot 4.0.2
- Spring Web
- Maven