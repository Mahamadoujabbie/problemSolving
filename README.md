# APS

## Description
APS `Account Processing System` is a small Java Spring Boot application that provides basic user, customer, account, and
transaction management with JWT-based authentication. This repository contains the application source, a seeder that can 
initialize default data, and Maven wrapper scripts for easy Windows builds.

## Table of contents
1. Features
2. folder layout
3. Configuration
4. API overview
5. Security / Authentication




# 1. Features
- User management (registration, login)
- Account, Customer, and Transaction APIs with CRUD operations
- JWT authentication and request filtering
- Startup data seeding via `Seeder`
- Configurable via `application.yaml` and environment variables

# 1. folder layout
## Spring Boot application with layered packages
  - APIs(controllers) ⇒ REST controllers (UserApi, AccountApi, CustomerApi, TransactionApi)
  - services          ⇒ business logic
  - repositories      ⇒ Spring Data JPA repositories
  - entities/dto      ⇒ data model and transfer objects
  - securities        ⇒ JWT, password hashing and filters
  - seeder            ⇒ startup data population

# Folder summary
- `src/main/java` - application source
- `src/main/resources` - configuration and static assets but no web UI for now




# 3. Configuration
- configuration file     ⇒ `application.yaml`.
  - server.port          ⇒ port to run the app
  - spring.datasource    ⇒  datasource configuration
  - seeder               ⇒ seeder behavior 




## API overview 

# 1. User API
- POST /user/login      ⇒  authenticate and receive a JWT
       - Body           ⇒ { "username": "...", "password": "..." }
       - Response       ⇒ { "token": "<jwt>" }
- POST /user/register   ⇒ create a new user (if implemented)

`not yet implemented`
# 2. Account API
- GET /accounts - list accounts
- POST /accounts - create account
- GET /accounts/{id} - get account details
- PUT /accounts/{id} - update
- DELETE /accounts/{id} - delete

`not yet implemented`
# 3.Customer API
- GET /customers
- POST /customers
- GET /customers/{id}
- PUT /customers/{id}
- DELETE /customers/{id}

`not yet implemented`
# 4. Transaction API
- GET /transactions
- POST /transactions
- GET /transactions/{id}


Authentication & security
- The application uses JWT for authentication. Typical flow:
   1. POST credentials to `/user/login`.
   2. Server responds with a JWT token.
   3. Add `Authorization: Bearer <token>` header to subsequent requests to protected endpoints.
- Token creation and filtering logic is in `jwtConfig package`.


