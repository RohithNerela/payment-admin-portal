# Payment Admin Portal

A full-stack payment management system with React frontend and Spring Boot backend.

## Tech Stack

### Frontend
- React 18 with Vite
- Material UI (MUI)
- Axios for API calls
- React Router v6
- JWT Authentication

### Backend
- Java 17
- Spring Boot 3.2
- Spring Security with JWT
- MongoDB

## Project Structure

```
project/
├── frontend/          # React frontend
│   ├── src/
│   │   ├── components/
│   │   ├── services/
│   │   ├── context/
│   │   └── App.jsx
│   └── package.json
├── backend/           # Spring Boot backend
│   ├── src/main/java/com/payment/portal/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── model/
│   │   ├── security/
│   │   └── config/
│   └── pom.xml
└── README.md
```

## Prerequisites

- Node.js 18+
- Java 17+
- MongoDB

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/payment-admin-portal.git
cd payment-admin-portal
```

### 2. Start MongoDB

Make sure MongoDB is running on `localhost:27017`

### 3. Start the Backend

```bash
cd backend
./mvnw spring-boot:run
```

Backend runs on http://localhost:8080

### 4. Start the Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on http://localhost:3000

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/auth/register | Register new user |
| POST | /api/auth/login | Login and get JWT token |
| GET | /api/users | List all users (Admin only) |
| GET | /api/payments | List all payments |
| POST | /api/payments | Create new payment |
| PUT | /api/payments/:id | Update payment |
| DELETE | /api/payments/:id | Delete payment |

## Environment Variables

### Frontend (.env)
```
VITE_API_URL=http://localhost:8080/api
```

### Backend (application.properties)
```
spring.data.mongodb.uri=mongodb://localhost:27017/payment_portal
jwt.secret=your-secret-key
jwt.expiration=86400000
```

## Features

- User Authentication (Login/Register)
- JWT-based Authorization
- Role-based Access Control (USER/ADMIN)
- Dashboard with Payment Statistics
- Payment Management (CRUD)
- User Management (Admin only)
- Responsive Material UI Design

## License

MIT
