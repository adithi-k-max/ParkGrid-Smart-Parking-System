# 🚗 ParkGrid – Smart Urban Mobility & Automated Parking Slot Allocation

**Project ID:** PS011  
**Team ID:** PS11-S62-16  
**Course:** 24SDCS03R – SOA Programming and Microservices

## 📌 About the Project

ParkGrid is a smart parking management backend system designed to make parking operations more organized and efficient.

In busy places such as shopping malls, hospitals, and commercial areas, finding available parking spaces can be time-consuming.

ParkGrid addresses this problem through a modular microservices-based architecture that manages authentication, parking slots, allocation, bookings, and billing.

## 🎯 Project Objectives

- Manage parking slots and their availability.
- Support parking slot allocation.
- Maintain parking booking records.
- Manage billing and payment records.
- Provide secure authentication using JWT.
- Enable communication and service discovery between microservices.
- Maintain independent databases for individual services.

## 🏗️ System Architecture

ParkGrid follows a microservices architecture consisting of seven independent Spring Boot applications.

### Architecture Flow

Client / Postman  
↓  
API Gateway  
↓  
Eureka Service Discovery  
↓  
Individual Microservices  
↓  
Separate PostgreSQL Databases

### Microservices

| Service | Responsibility | Port |
|---|---|---|
| Auth Service | Authentication and JWT generation | 8080 |
| Parking Service | Parking zones and slot management | 8082 |
| Allocation Service | Parking slot allocation | 8083 |
| Booking Service | Booking management | 8094 |
| Billing Service | Billing and payment records | 8085 |
| API Gateway | Central entry point and request routing | 8086 |
| Eureka Server | Service registration and discovery | 8761 |

## ⚙️ Technology Stack

- **Language:** Java
- **Backend Framework:** Spring Boot
- **Microservices:** Spring Cloud
- **Service Discovery:** Netflix Eureka
- **API Gateway:** Spring Cloud Gateway
- **Authentication:** Spring Security and JWT
- **Database:** PostgreSQL
- **API Testing:** Postman
- **Development Environment:** Spring Tool Suite (STS)

## 🗄️ Database Architecture

ParkGrid follows the Database-per-Service approach.

Each business microservice maintains its own PostgreSQL database.

| Microservice | Database |
|---|---|
| Auth Service | parkgrid_auth |
| Parking Service | parkgrid_parking |
| Allocation Service | parkgrid_allocation |
| Booking Service | parkgrid_booking |
| Billing Service | parkgrid_billing |

This approach helps maintain data separation and independent service management.

## 🔐 Authentication

JWT-based authentication is implemented through the Auth Service.

1. The user sends login credentials.
2. The Auth Service validates the credentials.
3. A JWT token is generated.
4. The client uses the token as a Bearer token when accessing protected endpoints.

### Authentication Endpoints

**Login:**

`POST /auth/login`

**Protected Endpoint:**

`GET /auth/protected`

Requests are accessed through the API Gateway at port 8086.

## 🌐 API Gateway

The API Gateway provides a single entry point for client requests.

It routes requests to the appropriate microservice using configured service routes and Eureka service discovery.

Example:

`http://localhost:8086/parking/api/parking/slots`

## 🧪 Testing

The backend services have been tested using Postman.

Verified operations include:

- JWT token generation.
- Access to protected endpoints.
- Parking slot retrieval.
- Allocation record retrieval.
- Booking record retrieval.
- Billing record retrieval.
- API Gateway routing.
- Microservice registration through Eureka.

## 🚀 Future Enhancements

- IoT-based parking occupancy detection.
- QR-based vehicle entry and exit.
- Online payment integration.
- Mobile application.
- AI-based parking demand prediction.
- Advanced parking analytics.

## 👩‍💻 Team

**Team ID:** PS11-S62-16

Developed as part of the SOA Programming and Microservices course project.

---

⭐ If you find this project interesting, feel free to explore the repository!
