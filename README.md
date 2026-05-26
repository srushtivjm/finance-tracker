# Finance Tracker API

A Spring Boot REST API project for managing personal finance transactions.

## Features

- Create Income and Expense transactions
- Update transactions
- Delete transactions
- Get all transactions
- Get transaction by ID
- Search transactions
- Filter by category
- Filter by date
- Filter by type
- Monthly summary
- Total income
- Total expense
- Current balance
- Sort by amount
- Sort by date
- Recent transactions
- Validation handling
- Swagger API documentation

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Swagger/OpenAPI
- Postman

## Swagger URL

http://localhost:8080/swagger-ui/index.html

## API Endpoints

### Transaction APIs

| Method | Endpoint                          |
|--------|-----------------------------------|
| POST   | /transactions                     |
| GET    | /transactions                     |
| GET    | /transactions/{id}                |
| PUT    | /transactions/{id}                |
| DELETE | /transactions/{id}                |
| GET    | /transactions/income              |
| GET    | /transactions/expense             |
| GET    | /transactions/balance             |
| GET    | /transactions/category/{category} |
| GET    | /transactions/date/{date}         |
| GET    | /transactions/type/{type}         |
| GET    | /transactions/search/{keyword}    |
| GET    | /transactions/month/{month}       |
| GET    | /transactions/recent              |
| GET    | /transactions/sort/amount         |
| GET    | /transactions/sort/date           |

## How to Run

1. Clone the repository
2. Open project in IntelliJ
3. Configure MySQL database
4. Run FinanceTrackerApplication
5. Open Swagger UI

## Author

Srushti Dhanani