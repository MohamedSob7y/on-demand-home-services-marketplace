# On-Demand Home Services Marketplace

A distributed backend system for booking home service professionals such as plumbers, cleaners, carpenters, and electricians.

The project demonstrates microservices, EJBs, RabbitMQ asynchronous messaging, REST APIs, Dockerized MySQL databases, and Postman testing.

## Technologies Used

- Java
- Spring Boot
- Jakarta EE / EJB
- WildFly
- RabbitMQ
- MySQL
- Docker
- Postman

## Architecture

The system is divided into four independent services:

| Service | Technology | Port | Database |
|---|---|---|---|
| User Service | Spring Boot | 8081 | user_db |
| Catalog Service | Spring Boot | 8082 | catalog_db |
| Booking Service | Jakarta EE / EJB | 8080 | booking_db |
| Notification Service | Spring Boot | 8083 | notification_db |

Each service has its own database. Services communicate with each other through REST APIs and use RabbitMQ for asynchronous notifications.

How To Access Data base 

docker exec -it user-db mysql -u root -p     in HomePath
Password : root
USE user_db
SELECT * FROM users ; 
## Main Features

- Register customers, providers, and admins
- Login using registered credentials
- Wallet management for customers
- Add service categories
- Create and update provider service offers
- Browse offers by category
- Book professional services
- Validate wallet balance before booking
- Deduct payment from customer wallet
- Store booking records
- Send asynchronous notifications using RabbitMQ
- View user-specific notifications
- View booking history and provider completed services

## EJB Usage

The Booking Service is implemented using Jakarta EE and EJB.

EJB types used:

- Stateless Session Beans:
  - BookingService
  - BookingRepository
  - UserClient
  - CatalogClient
  - RabbitMQPublisher

- Singleton Bean:
  - AppConfig

The BookingRepository uses JDBC to store booking records in booking_db.

## How to Run

### 1. Start Docker services

```bash
docker compose up -d
How to Run
1. Start Docker services

Run this command from the root folder:

docker compose up -d

This starts:

RabbitMQ
user-db
catalog-db
booking-db
notification-db

RabbitMQ Management UI:

http://localhost:15672

Default credentials:

Username: guest
Password: guest
2. Start Spring Boot services

Run the following services from IntelliJ IDEA:

user-service          -> http://localhost:8081
catalog-service       -> http://localhost:8082
notification-service  -> http://localhost:8083
3. Start Booking Service

Deploy booking-service on WildFly.

Booking Service URL:

http://localhost:8080/booking-service
4. Import Postman Collection

Import the Postman collection from:

postman/Home-Services-Marketplace.postman_collection.json
Main Endpoints
User Service
POST http://localhost:8081/api/users/register
POST http://localhost:8081/api/users/login
GET  http://localhost:8081/api/users
GET  http://localhost:8081/api/users/{id}
GET  http://localhost:8081/api/users/{id}/wallet
POST http://localhost:8081/api/users/{id}/wallet/add?amount=100
POST http://localhost:8081/api/users/{id}/wallet/deduct?amount=80
Catalog Service
POST http://localhost:8082/api/catalog/categories
GET  http://localhost:8082/api/catalog/categories
POST http://localhost:8082/api/catalog/offers?categoryId=1
GET  http://localhost:8082/api/catalog/offers
GET  http://localhost:8082/api/catalog/offers/{offerId}
GET  http://localhost:8082/api/catalog/offers/category/{categoryName}
GET  http://localhost:8082/api/catalog/offers/provider/{providerId}
PUT  http://localhost:8082/api/catalog/offers/{offerId}
Booking Service
POST http://localhost:8080/booking-service/api/bookings
GET  http://localhost:8080/booking-service/api/bookings
GET  http://localhost:8080/booking-service/api/bookings/customer/{customerId}
GET  http://localhost:8080/booking-service/api/bookings/provider/{providerId}
Notification Service
GET http://localhost:8083/api/notifications
GET http://localhost:8083/api/notifications/user/{userId}
GET http://localhost:8083/api/notifications/user/{userId}/unread
PUT http://localhost:8083/api/notifications/{id}/read
Database Verification
Booking DB
docker exec -it booking-db mysql -u root -p
USE booking_db;
SELECT * FROM bookings;
User DB
docker exec -it user-db mysql -u root -p
USE user_db;
SELECT * FROM users;
Catalog DB
docker exec -it catalog-db mysql -u root -p
USE catalog_db;
SELECT * FROM categories;
SELECT * FROM service_offers;
Notification DB
docker exec -it notification-db mysql -u root -p
USE notification_db;
SELECT * FROM notifications;
Postman Collection

A complete Postman collection is available in the postman folder.
Demo video link: https://drive.google.com/file/d/1kuqvt-knQw5eH96Mf1FK6D9CA7nMKsvI/view?usp=sharing
