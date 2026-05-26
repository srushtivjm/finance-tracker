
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

## Swagger UI
Post transaction
<img width="957" height="543" alt="POST_transaction" src="https://github.com/user-attachments/assets/6299178c-b0a6-47c6-b0d9-0e88a58b99a0" />

Get transaction
<img width="936" height="862" alt="GET_transaction" src="https://github.com/user-attachments/assets/00c53ff5-f80c-406e-b832-3dd9324fdaa8" />

Get transaction By Id
<img width="937" height="537" alt="Get_transaction_id" src="https://github.com/user-attachments/assets/1f270358-2f7a-42d5-b8c0-0f9539605c6c" />

Put transaction
<img width="913" height="551" alt="PUT_transaction_id" src="https://github.com/user-attachments/assets/f6875081-e12c-4b0c-8898-092e87ce5a2e" />

Get transaction expence
<img width="913" height="466" alt="GET_transaction_expense" src="https://github.com/user-attachments/assets/cb798b58-ff00-4dc5-8c99-32747e85c8e5" />

Get transaction type expance
<img width="906" height="576" alt="GET_transaction_type_expence" src="https://github.com/user-attachments/assets/76d9bf52-430b-4d50-9735-54311c21a095" />

Get Transaction 
<img width="911" height="462" alt="GET_transactions_income" src="https://github.com/user-attachments/assets/eb067e47-3b77-4442-bbd4-d28dd82fb3c9" />

Get Balance
<img width="912" height="452" alt="GET_transaction_balance" src="https://github.com/user-attachments/assets/e592dbc9-29df-4531-bbd8-57aabb91b949" />

Get transaction By category
<img width="911" height="546" alt="GET_transaction_category" src="https://github.com/user-attachments/assets/5af6d9a3-59ad-45b2-a3a8-c306704d0773" />

Get transaction By date
<img width="912" height="567" alt="GET_transaction_date" src="https://github.com/user-attachments/assets/dc86836b-cb19-4594-b682-39555fe68826" />

Get transaction By month
<img width="907" height="470" alt="GET_transaction_month" src="https://github.com/user-attachments/assets/fbf4f811-84b1-4ab6-8781-9d043f6a2ae4" />

Get transaction search By Keyword
<img width="911" height="715" alt="GET_transaction_search_keyword" src="https://github.com/user-attachments/assets/fd9f284a-3f46-46ad-8803-0f6985550323" />

Get transaction By recent transaction
<img width="907" height="701" alt="GET_transaction_recent" src="https://github.com/user-attachments/assets/e203d2a7-70b1-4f44-9537-91f0ef006701" />

Get transaction sort By amount
<img width="908" height="707" alt="GET_transaction_sort_amount" src="https://github.com/user-attachments/assets/a0e8f4d9-3004-456d-b367-b98945ddbef7" />

Get Transaction income
<img width="907" height="575" alt="GET_transaction_income" src="https://github.com/user-attachments/assets/605da17a-d1ea-444d-b7a7-490a6dc01abe" />

Get transaction sort By date
<img width="918" height="720" alt="GET_transavtion_sort_date" src="https://github.com/user-attachments/assets/e81c9629-5b3e-46b9-8f62-48eb5a862138" />

Delete Transaction
<img width="910" height="487" alt="DELETE_transactions_id" src="https://github.com/user-attachments/assets/f96209e7-c269-45aa-85bf-8dfdeae44c24" />

Post Negetive input
<img width="915" height="317" alt="POST_error" src="https://github.com/user-attachments/assets/b847d5e5-4ba8-4d2d-aeb6-c8725ba8108c" />




## Author

Srushti Dhanani
