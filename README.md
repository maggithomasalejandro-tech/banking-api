# Banking API

A REST API simulating core banking operations — built as part of my backend development portfolio.

I built this to get hands-on experience with Spring Boot and REST API design,
focusing on clean architecture and real-world patterns rather than just tutorials.

## What it does

Users can be registered and linked to bank accounts. Each account supports
deposits and withdrawals, and every operation is recorded as a transaction.
Errors return clear, structured responses instead of generic server crashes.

## Tech stack

- Java 21
- Spring Boot 3.5
- Spring Data JPA + Hibernate
- Spring Security
- H2 (in-memory database)
- Maven

## Endpoints

### Users
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Register a new user |
| GET | `/api/users` | List all users |
| GET | `/api/users/{id}` | Get user by ID |
| DELETE | `/api/users/{id}` | Delete user |

### Accounts
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/accounts` | Open a new account |
| GET | `/api/accounts/{id}` | Get account details |
| GET | `/api/accounts/user/{userId}` | Get all accounts for a user |
| POST | `/api/accounts/{id}/deposit` | Deposit money |
| POST | `/api/accounts/{id}/withdraw` | Withdraw money |
| GET | `/api/accounts/{id}/transactions` | View transaction history |

## Running locally
```bash
git clone https://github.com/ThomasMaggi/banking-api.git
```

Open the project in IntelliJ, run `BankingApiApplication.java` and the server
will start on `http://localhost:8080`.

To explore the database, go to `http://localhost:8080/h2-console` and connect with:
- JDBC URL: `jdbc:h2:mem:bankingdb`
- Username: `sa`
- Password: *(leave empty)*

## Example requests

Create a user:
```json
POST /api/users
{
    "name": "Thomas Maggi",
    "email": "thomas@gmail.com",
    "password": "123456"
}
```

Open an account for that user:
```json
POST /api/accounts
{
    "user": { "id": 1 }
}
```

Deposit money:
```
POST /api/accounts/1/deposit?amount=1000
```

Withdraw money:
```
POST /api/accounts/1/withdraw?amount=200
```

## Author

Thomas Alejandro Maggi — [GitHub](https://github.com/maggithomasalejandro-tech) · [LinkedIn](https://linkedin.com/in/thomas-maggi/)