# BookMyShow Backend (Core Services)

A lightweight Spring Boot backend handling the core **User Authentication** and **Ticket Booking** mechanics for a BookMyShow application.

##  Key Features

* **User Service:** Secure registration, JWT-based login, and role-based access control.
* **Booking Service:** Real-time show seat selection, temporary seat locking, and booking status management (`PENDING`, `CONFIRMED`).

##  Tech Stack

* **Backend:** Java, Spring Boot (Security, Data JPA, Web)
* **Database:** MySQL / PostgreSQL
* **Caching:** Redis (for fast seat-locking)

##  Core API Endpoints

### Auth

* `POST /api/v1/auth/register` - Create a new account
* `POST /api/v1/auth/login` - Authenticate & receive JWT

### Bookings

* `GET /api/v1/shows/{showId}/seats` - View seat availability
* `POST /api/v1/bookings/initiate` - Lock seats and start booking
* `POST /api/v1/bookings/{bookingId}/confirm` - Finalize booking post-payment

##  Quick Start

1. **Clone the repo:**
```bash
git clone https://github.com/yourusername/bookmyshow-backend.git
cd bookmyshow-backend

```


2. **Configure Database:**
Update your database credentials and JWT secret in `src/main/resources/application.properties`.
3. **Build & Run:**

```bash
   mvn clean spring-boot:run

```

```

```
