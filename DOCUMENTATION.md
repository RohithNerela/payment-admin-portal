# Payment Admin Portal - Complete Documentation

## Table of Contents
1. [Project Overview](#1-project-overview)
2. [Technology Stack](#2-technology-stack)
3. [System Architecture](#3-system-architecture)
4. [Project Structure](#4-project-structure)
5. [Backend Implementation](#5-backend-implementation)
6. [Frontend Implementation](#6-frontend-implementation)
7. [API Documentation](#7-api-documentation)
8. [Security Implementation](#8-security-implementation)
9. [Database Schema](#9-database-schema)
10. [Setup & Installation](#10-setup--installation)
11. [Deployment Guide](#11-deployment-guide)
12. [Testing](#12-testing)

---

## 1. Project Overview

### 1.1 Introduction
The Payment Admin Portal is a comprehensive full-stack web application designed for managing payment transactions, user accounts, and administrative operations. It provides a secure, scalable, and user-friendly interface for businesses to handle their payment processing needs.

### 1.2 Key Features
- **User Authentication**: Secure login and registration with JWT tokens
- **Role-Based Access Control**: USER and ADMIN roles with different permissions
- **Dashboard Analytics**: Visual representation of payment statistics
- **Payment Management**: Create, view, update, and delete payments
- **User Management**: Admin-only access to manage system users
- **Responsive Design**: Mobile-friendly Material UI interface

### 1.3 Objectives
- Provide secure authentication and authorization
- Enable efficient payment transaction management
- Offer intuitive admin dashboard with analytics
- Ensure scalability and maintainability
- Follow industry best practices for security

---

## 2. Technology Stack

### 2.1 Frontend Technologies
| Technology | Version | Purpose |
|------------|---------|---------|
| React | 18.2.0 | UI Library |
| Vite | 5.1.4 | Build Tool |
| Material UI | 5.15.10 | Component Library |
| React Router | 6.22.1 | Client-side Routing |
| Axios | 1.6.7 | HTTP Client |

### 2.2 Backend Technologies
| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming Language |
| Spring Boot | 3.2.2 | Application Framework |
| Spring Security | 6.x | Security Framework |
| Spring Data MongoDB | 3.x | Database Access |
| JJWT | 0.12.5 | JWT Token Handling |
| Lombok | 1.18.x | Code Generation |

### 2.3 Database
| Technology | Purpose |
|------------|---------|
| MongoDB | NoSQL Database |
| MongoDB Atlas | Cloud Database Service |

### 2.4 Deployment Platforms
| Platform | Purpose |
|----------|---------|
| Vercel | Frontend Hosting |
| Render | Backend Hosting |
| GitHub | Version Control |

---

## 3. System Architecture

### 3.1 High-Level Architecture
```
┌─────────────────┐     ┌─────────────────┐     ┌─────────────────┐
│                 │     │                 │     │                 │
│   React App     │────▶│  Spring Boot    │────▶│    MongoDB      │
│   (Vercel)      │     │   (Render)      │     │   (Atlas)       │
│                 │     │                 │     │                 │
└─────────────────┘     └─────────────────┘     └─────────────────┘
       │                        │
       │    HTTPS + JWT         │
       └────────────────────────┘
```

### 3.2 Authentication Flow
```
┌──────────┐      ┌──────────┐      ┌──────────┐      ┌──────────┐
│  User    │      │ Frontend │      │ Backend  │      │ MongoDB  │
└────┬─────┘      └────┬─────┘      └────┬─────┘      └────┬─────┘
     │                 │                 │                 │
     │ 1. Login        │                 │                 │
     │────────────────▶│                 │                 │
     │                 │ 2. POST /login  │                 │
     │                 │────────────────▶│                 │
     │                 │                 │ 3. Verify User  │
     │                 │                 │────────────────▶│
     │                 │                 │◀────────────────│
     │                 │ 4. JWT Token    │                 │
     │                 │◀────────────────│                 │
     │ 5. Store Token  │                 │                 │
     │◀────────────────│                 │                 │
     │                 │                 │                 │
     │ 6. API Request  │                 │                 │
     │────────────────▶│                 │                 │
     │                 │ 7. Request+JWT  │                 │
     │                 │────────────────▶│                 │
     │                 │                 │ 8. Validate JWT │
     │                 │                 │────────────────▶│
     │                 │ 9. Response     │                 │
     │                 │◀────────────────│                 │
     │ 10. Display     │                 │                 │
     │◀────────────────│                 │                 │
```

### 3.3 Request/Response Flow
1. User interacts with React frontend
2. Frontend sends HTTP request with JWT token
3. Backend validates JWT token
4. Backend processes request and queries MongoDB
5. Backend returns JSON response
6. Frontend updates UI with response data

---

## 4. Project Structure

### 4.1 Complete Directory Structure
```
payment-admin-portal/
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   │   ├── auth/
│   │   │   │   ├── Login.jsx
│   │   │   │   └── Register.jsx
│   │   │   ├── common/
│   │   │   │   ├── Navbar.jsx
│   │   │   │   ├── Sidebar.jsx
│   │   │   │   └── ProtectedRoute.jsx
│   │   │   ├── dashboard/
│   │   │   │   ├── Dashboard.jsx
│   │   │   │   └── StatsCard.jsx
│   │   │   ├── payments/
│   │   │   │   ├── PaymentList.jsx
│   │   │   │   └── PaymentForm.jsx
│   │   │   └── users/
│   │   │       └── UserList.jsx
│   │   ├── context/
│   │   │   └── AuthContext.jsx
│   │   ├── services/
│   │   │   ├── api.js
│   │   │   ├── authService.js
│   │   │   ├── paymentService.js
│   │   │   └── userService.js
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
│
├── backend/
│   ├── src/main/java/com/payment/portal/
│   │   ├── config/
│   │   │   ├── CorsConfig.java
│   │   │   ├── MongoConfig.java
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   ├── AuthController.java
│   │   │   ├── PaymentController.java
│   │   │   ├── UserController.java
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── dto/
│   │   │   ├── AuthRequest.java
│   │   │   ├── AuthResponse.java
│   │   │   ├── RegisterRequest.java
│   │   │   ├── PaymentRequest.java
│   │   │   ├── UserDto.java
│   │   │   └── ApiResponse.java
│   │   ├── model/
│   │   │   ├── User.java
│   │   │   └── Payment.java
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   └── PaymentRepository.java
│   │   ├── security/
│   │   │   ├── JwtUtil.java
│   │   │   ├── JwtAuthenticationFilter.java
│   │   │   ├── CustomUserDetails.java
│   │   │   └── CustomUserDetailsService.java
│   │   ├── service/
│   │   │   ├── AuthService.java
│   │   │   ├── PaymentService.java
│   │   │   └── UserService.java
│   │   └── PaymentPortalApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
├── README.md
├── DOCUMENTATION.md
└── .gitignore
```

---

## 5. Backend Implementation

### 5.1 Main Application Class
```java
@SpringBootApplication
public class PaymentPortalApplication {
    public static void main(String[] args) {
        SpringApplication.run(PaymentPortalApplication.class, args);
    }
}
```

### 5.2 User Model
```java
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String name;
    @Indexed(unique = true)
    private String email;
    private String password;
    private Role role;  // USER, ADMIN
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```

### 5.3 Payment Model
```java
@Document(collection = "payments")
public class Payment {
    @Id
    private String id;
    private String description;
    private BigDecimal amount;
    private Status status;  // PENDING, COMPLETED, FAILED
    private String recipientName;
    private String recipientEmail;
    private String userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```

### 5.4 Security Configuration
```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource))
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/users/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
```

### 5.5 JWT Utility Class
```java
@Component
public class JwtUtil {
    public String generateToken(String username, String role) {
        return Jwts.builder()
            .claims(Map.of("role", role))
            .subject(username)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + expiration))
            .signWith(getSigningKey())
            .compact();
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}
```

---

## 6. Frontend Implementation

### 6.1 Auth Context (State Management)
```javascript
export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [token, setToken] = useState(localStorage.getItem('token'));

  const login = async (email, password) => {
    const response = await authService.login(email, password);
    localStorage.setItem('token', response.token);
    localStorage.setItem('user', JSON.stringify(response.user));
    setToken(response.token);
    setUser(response.user);
  };

  const logout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    setToken(null);
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, token, login, logout, isAuthenticated, isAdmin }}>
      {children}
    </AuthContext.Provider>
  );
};
```

### 6.2 API Service with Interceptors
```javascript
const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL,
  headers: { 'Content-Type': 'application/json' }
});

// Add JWT token to all requests
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Handle 401 errors (redirect to login)
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);
```

### 6.3 Protected Route Component
```javascript
const ProtectedRoute = ({ children, adminOnly = false }) => {
  const { isAuthenticated, isAdmin, loading } = useAuth();

  if (loading) return <CircularProgress />;
  if (!isAuthenticated()) return <Navigate to="/login" />;
  if (adminOnly && !isAdmin()) return <Navigate to="/dashboard" />;

  return children;
};
```

### 6.4 App Routing
```javascript
function App() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />
      <Route path="/dashboard" element={
        <ProtectedRoute><Dashboard /></ProtectedRoute>
      } />
      <Route path="/payments" element={
        <ProtectedRoute><PaymentList /></ProtectedRoute>
      } />
      <Route path="/users" element={
        <ProtectedRoute adminOnly><UserList /></ProtectedRoute>
      } />
    </Routes>
  );
}
```

---

## 7. API Documentation

### 7.1 Authentication Endpoints

#### Register User
```
POST /api/auth/register
Content-Type: application/json

Request:
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}

Response (200 OK):
{
  "token": "eyJhbGciOiJIUzM4NCJ9...",
  "user": {
    "id": "65abc123...",
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER",
    "createdAt": "2024-01-28T10:30:00"
  }
}
```

#### Login User
```
POST /api/auth/login
Content-Type: application/json

Request:
{
  "email": "john@example.com",
  "password": "password123"
}

Response (200 OK):
{
  "token": "eyJhbGciOiJIUzM4NCJ9...",
  "user": {
    "id": "65abc123...",
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER",
    "createdAt": "2024-01-28T10:30:00"
  }
}
```

### 7.2 Payment Endpoints

#### Get All Payments
```
GET /api/payments
Authorization: Bearer <token>

Response (200 OK):
{
  "payments": [
    {
      "id": "65def456...",
      "description": "Invoice #1234",
      "amount": 150.00,
      "status": "COMPLETED",
      "recipientName": "Jane Smith",
      "recipientEmail": "jane@example.com",
      "createdAt": "2024-01-28T10:30:00"
    }
  ]
}
```

#### Create Payment
```
POST /api/payments
Authorization: Bearer <token>
Content-Type: application/json

Request:
{
  "description": "Invoice #1234",
  "amount": 150.00,
  "status": "PENDING",
  "recipientName": "Jane Smith",
  "recipientEmail": "jane@example.com"
}

Response (200 OK):
{
  "id": "65def456...",
  "description": "Invoice #1234",
  "amount": 150.00,
  "status": "PENDING",
  ...
}
```

#### Update Payment
```
PUT /api/payments/{id}
Authorization: Bearer <token>
Content-Type: application/json

Request:
{
  "status": "COMPLETED"
}

Response (200 OK):
{
  "id": "65def456...",
  "status": "COMPLETED",
  ...
}
```

#### Delete Payment
```
DELETE /api/payments/{id}
Authorization: Bearer <token>

Response (200 OK):
{
  "message": "Payment deleted successfully"
}
```

### 7.3 User Endpoints (Admin Only)

#### Get All Users
```
GET /api/users
Authorization: Bearer <admin-token>

Response (200 OK):
{
  "users": [
    {
      "id": "65abc123...",
      "name": "John Doe",
      "email": "john@example.com",
      "role": "USER",
      "createdAt": "2024-01-28T10:30:00"
    }
  ]
}
```

#### Delete User
```
DELETE /api/users/{id}
Authorization: Bearer <admin-token>

Response (200 OK):
{
  "message": "User deleted successfully"
}
```

---

## 8. Security Implementation

### 8.1 JWT Token Structure
```
Header:
{
  "alg": "HS384",
  "typ": "JWT"
}

Payload:
{
  "role": "USER",
  "sub": "user@example.com",
  "iat": 1706445600,
  "exp": 1706532000
}
```

### 8.2 Security Features
| Feature | Implementation |
|---------|----------------|
| Password Hashing | BCrypt with strength 10 |
| Token Expiration | 24 hours (configurable) |
| CORS Protection | Whitelist allowed origins |
| CSRF Protection | Disabled (stateless JWT) |
| Role-Based Access | @PreAuthorize annotations |

### 8.3 Security Best Practices
1. Passwords are never stored in plain text
2. JWT tokens are signed with HS384 algorithm
3. Sensitive endpoints require authentication
4. Admin endpoints require ADMIN role
5. Token expiration prevents indefinite access
6. CORS configured for specific origins only

---

## 9. Database Schema

### 9.1 Users Collection
```javascript
{
  "_id": ObjectId("..."),
  "name": "John Doe",
  "email": "john@example.com",      // unique index
  "password": "$2a$10$...",          // BCrypt hash
  "role": "USER",                    // USER or ADMIN
  "createdAt": ISODate("..."),
  "updatedAt": ISODate("...")
}
```

### 9.2 Payments Collection
```javascript
{
  "_id": ObjectId("..."),
  "description": "Invoice #1234",
  "amount": NumberDecimal("150.00"),
  "status": "PENDING",               // PENDING, COMPLETED, FAILED
  "recipientName": "Jane Smith",
  "recipientEmail": "jane@example.com",
  "userId": "65abc123...",           // Reference to user
  "createdAt": ISODate("..."),
  "updatedAt": ISODate("...")
}
```

### 9.3 Indexes
```javascript
// Users collection
db.users.createIndex({ "email": 1 }, { unique: true })

// Payments collection
db.payments.createIndex({ "userId": 1 })
db.payments.createIndex({ "status": 1 })
db.payments.createIndex({ "createdAt": -1 })
```

---

## 10. Setup & Installation

### 10.1 Prerequisites
- Node.js 18+ (for frontend)
- Java 17+ (for backend)
- MongoDB 6+ (local or Atlas)
- Git

### 10.2 Clone Repository
```bash
git clone https://github.com/RohithNerela/payment-admin-portal.git
cd payment-admin-portal
```

### 10.3 Backend Setup
```bash
cd backend

# Configure application.properties
# Update MongoDB URI and JWT secret

# Run with Maven
./mvnw spring-boot:run

# Or build JAR and run
./mvnw clean package -DskipTests
java -jar target/portal-1.0.0.jar
```

### 10.4 Frontend Setup
```bash
cd frontend

# Install dependencies
npm install

# Configure environment
echo "VITE_API_URL=http://localhost:8080/api" > .env

# Run development server
npm run dev

# Build for production
npm run build
```

### 10.5 Environment Variables

#### Backend (application.properties)
```properties
server.port=8080
spring.data.mongodb.uri=mongodb://localhost:27017/payment_portal
jwt.secret=your-256-bit-secret-key-minimum-32-characters
jwt.expiration=86400000
cors.allowed-origins=http://localhost:3000
```

#### Frontend (.env)
```
VITE_API_URL=http://localhost:8080/api
```

---

## 11. Deployment Guide

### 11.1 Deploy Frontend to Vercel

1. **Connect GitHub Repository**
   - Go to https://vercel.com
   - Click "Import Project"
   - Select your GitHub repository
   - Choose the `frontend` folder as root directory

2. **Configure Build Settings**
   ```
   Framework Preset: Vite
   Build Command: npm run build
   Output Directory: dist
   Install Command: npm install
   ```

3. **Set Environment Variables**
   ```
   VITE_API_URL = https://your-backend.onrender.com/api
   ```

4. **Deploy**
   - Click "Deploy"
   - Wait for build to complete
   - Your frontend is live!

### 11.2 Deploy Backend to Render

1. **Connect GitHub Repository**
   - Go to https://render.com
   - Click "New" → "Web Service"
   - Connect your GitHub repository

2. **Configure Service**
   ```
   Name: payment-portal-api
   Region: Oregon (US West)
   Branch: main
   Root Directory: backend
   Runtime: Java
   Build Command: ./mvnw clean package -DskipTests
   Start Command: java -jar target/portal-1.0.0.jar
   ```

3. **Set Environment Variables**
   ```
   SPRING_DATA_MONGODB_URI = mongodb+srv://user:pass@cluster.mongodb.net/payment_portal
   JWT_SECRET = your-production-secret-key
   JWT_EXPIRATION = 86400000
   CORS_ALLOWED_ORIGINS = https://your-frontend.vercel.app
   ```

4. **Deploy**
   - Click "Create Web Service"
   - Wait for build and deployment
   - Your backend is live!

### 11.3 MongoDB Atlas Setup

1. **Create Cluster**
   - Go to https://cloud.mongodb.com
   - Create free M0 cluster
   - Choose cloud provider and region

2. **Configure Access**
   - Create database user
   - Add IP address to whitelist (0.0.0.0/0 for all)

3. **Get Connection String**
   ```
   mongodb+srv://username:password@cluster.mongodb.net/payment_portal
   ```

### 11.4 Post-Deployment Checklist
- [ ] Frontend can reach backend API
- [ ] Backend can connect to MongoDB
- [ ] CORS is configured correctly
- [ ] Environment variables are set
- [ ] JWT secret is secure and unique
- [ ] SSL/HTTPS is enabled

---

## 12. Testing

### 12.1 API Testing with cURL

#### Register User
```bash
curl -X POST https://your-api.onrender.com/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","password":"password123"}'
```

#### Login
```bash
curl -X POST https://your-api.onrender.com/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}'
```

#### Create Payment (with token)
```bash
curl -X POST https://your-api.onrender.com/api/payments \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"description":"Test Payment","amount":100.00,"status":"PENDING"}'
```

### 12.2 Test Scenarios
| Scenario | Expected Result |
|----------|-----------------|
| Register with valid data | 200 OK with token |
| Register with existing email | 400 Bad Request |
| Login with correct credentials | 200 OK with token |
| Login with wrong password | 401 Unauthorized |
| Access protected route without token | 401 Unauthorized |
| Access admin route as USER | 403 Forbidden |
| Create payment with valid data | 200 OK with payment |

---

## Summary

The Payment Admin Portal is a production-ready full-stack application featuring:

- **Secure Authentication**: JWT-based auth with role-based access control
- **Modern Frontend**: React 18 with Material UI for responsive design
- **Robust Backend**: Spring Boot 3 with Spring Security
- **Scalable Database**: MongoDB for flexible document storage
- **Cloud Deployment**: Vercel (frontend) and Render (backend)

### Repository
GitHub: https://github.com/RohithNerela/payment-admin-portal

### Live URLs
- Frontend: https://payment-admin-portal.vercel.app (update with actual URL)
- Backend: https://payment-portal-api.onrender.com (update with actual URL)

---

**Document Version**: 1.0
**Last Updated**: January 2026
**Author**: RohithNerela
