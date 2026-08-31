# NEXA — Full-Stack E-Commerce Application

NEXA is a modern full-stack e-commerce web application built using **Java Spring Boot** and **React.js**.

The application provides product management, user authentication, product browsing, shopping cart functionality, and order management through a RESTful backend and an interactive React frontend.

---

## 🚀 Features

### 👤 User Authentication
- User registration
- User login
- JWT-based authentication
- BCrypt password encryption
- Role-based authorization
- Protected REST APIs

### 📦 Product Management
- View all products
- View product by ID
- Product availability
- Product quantity management
- Product categories
- Product ratings
- Product details page

### 🛒 Shopping Cart
- Add products to cart
- Update product quantity
- Remove products from cart
- View cart items
- Cart validation
- Stock validation

### 📋 Order Management
- Place orders from cart
- Calculate order total
- Create order items
- View order details
- Order status management
- Automatically clear cart after successful order

### 🎨 Frontend
- Responsive React interface
- Modern minimalist UI
- Product listing
- Product details
- Login interface
- Animated interactions
- 3D hero section
- Smooth UI transitions
- Interactive product cards

---

# 🏗️ Architecture

```text
                    NEXA E-COMMERCE
                           │
             ┌─────────────┴─────────────┐
             │                           │
        FRONTEND                     BACKEND
             │                           │
        React + Vite                Spring Boot
             │                           │
       React Router                  REST APIs
             │                           │
          Axios                    Service Layer
             │                           │
             │                    Repository Layer
             │                           │
             │                     Hibernate/JPA
             │                           │
             └──────────────┬────────────┘
                            │
                        PostgreSQL


📁 Backend Package Structure

com.ecommerce
│
├── config
│   └── SecurityConfig
│
├── controller
│   ├── AuthController
│   ├── UserController
│   ├── ProductController
│   ├── CategoryController
│   ├── CartController
│   ├── CartItemController
│   └── OrderController
│
├── dto
│
├── entity
│
├── exception
│
├── repository
│
├── security
│   ├── JwtService
│   ├── JwtAuthenticationFilter
│   └── CustomUserDetailsService
│
├── service
│
└── util

📁 Frontend Structure
src
│
├── assets
│
├── components
│   ├── 3d
│   ├── cart
│   ├── common
│   ├── layout
│   └── product
│
├── context
│
├── hooks
│
├── layouts
│
├── pages
│   ├── Home.jsx
│   ├── ProductDetails.jsx
│   └── Login.jsx
│
├── services
│   ├── api.js
│   ├── authService.js
│   ├── cartService.js
│   └── productService.js
│
├── utils
│
├── App.jsx
├── App.css
├── index.css
└── main.jsx
