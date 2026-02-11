# Question 4: Ecoomerce Product API

## Project Information
- *Port*: 8080
- *Base URL*: http://localhost:8080/api/products

## API Endpoints

### 1. GET All products
*Endpoint*: GET /api/products

*Description*: Retrieves all products.

*Response*: 200 OK

*Screenshot*:
![GET All products](images/image1.png)

---
### 2. GET Book by ID
*Endpoint*: GET /api/products/{productId}

*Description*: Retrieves a specific product by its ID.

*Example*: GET /api/products/1

*Response*: 200 OK

*Screenshot*:
![GET product by ID](images/image2.png)

---

### 3. GET products by category
*Endpoint*: GET /api/products/category/{category}

*Description*: Retrieves a specific product by its category.

*Example*: GET /api/products/category/electronics

*Response*: 200 OK

*Screenshot*:
![GET product by category](images/image3.png)

---
### 4. GET products by brand
*Endpoint*: GET /api/products/brand/{brand}

*Description*: Retrieves a specific product by its brand.

*Example*: GET /api/products/brand/samsung

*Response*: 200 OK

*Screenshot*:
![GET product by brand](images/image4.png)

---
### 5. GET products by keywords
*Endpoint*: GET /api/products/search?keyword={keyword}

*Description*: Retrieves a specific product by keyword search.

*Example*: GET /api/products/search?keyword=laptop

*Response*: 200 OK

*Screenshot*:
![GET product by search keyword](images/image5.png)

---
### 6. GET products within price range
*Endpoint*: GET /api/products/price-range?min={min}&max={max}

*Description*: Retrieves a specific product within a specified range.

*Example*: GET /api/products/price-range?min=100&max=500

*Response*: 200 OK

*Screenshot*:
![GET product by specified range](images/image6.png)

---

### 7. GET products with stockQunatity > 0
*Endpoint*: GET /api/products/in-stock

*Description*: Retrieves a specific product with stockQuantity>0.

*Example*: GET /api/products/1

*Response*: 200 OK

*Screenshot*:
![GET product by its stockQuantity](images/image7.png)

---

### 8. POST Add New product
*Endpoint*: POST /api/products

*Description*: Creates a new product.


*Response*: 200 OK (returns created product with ID)

*Screenshot*:
![POST Create product](images/image8.png)

---

### 9. PUT Update Product
*Endpoint*: PUT /api/products/{productId}

*Description*: Updates an existing product details.

*Example*: PUT /api/products/1


*Screenshot*:
![PUT Update product detail](images/image9.png)

---


### 10. PATCH Update StockQuantity
*Endpoint*: PUT /api/products/{productId}/stock?quantity={quantity}

*Description*: Updates an existing stockQuantity.

*Example*: PUT /api/products/1/stock?quantity=30


*Screenshot*:
![PATCH Update product's stockQuantity](images/image10.png)

---

### 11. DELETE Product
*Endpoint*: DELETE /api/products/{id}

*Description*: Deletes a product.

*Example*: DELETE /api/products/2

*Response*: "{Product} deleted successfully"

*Screenshot*:
![DELETE Product](images/image11.png)

---

## How to Run

1. Navigate to project directory:
bash
cd question4-ecommerce-api


2. Run the application:
bash
.\mvnw.cmd spring-boot:run


3. Application will start on port 8081

## Testing

Use Postman or any REST client to test the endpoints at:
http://localhost:8080/api/products

## Technologies Used
- Java 21
- Spring Boot 4.0.2
- Spring Web
- Maven