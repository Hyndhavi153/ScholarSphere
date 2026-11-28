# ScholarSphere – Digital Knowledge Platform & Content Access Management System

**Project ID:** PS029  
**Team Name:** PS29-S02-01  
**Course:** 24SDCS03R – SOA Programming and Microservices  
**Academic Year:** 2026–2027  
**Institution:** KL University

---

## 1. Project Introduction

ScholarSphere is a Digital Knowledge Platform designed to manage educational content and control user access securely. It uses a microservices architecture in which different services handle authentication, content management, access permissions, and usage tracking independently.

The system provides a centralized API Gateway and Eureka Service Discovery to enable communication between services.

## 2. Problem Statement

Traditional digital content platforms may have difficulties managing user authentication, content access permissions, and usage information in a centralized and scalable manner.

When all functionalities are maintained in a single application, changes to one module can affect other modules. This can make maintenance, scalability, and independent development difficult.

ScholarSphere addresses these challenges by dividing the platform into independent microservices.

## 3. Existing System

In a traditional content management system:

- Authentication and content management may be tightly connected.
- Access permissions can be difficult to manage.
- Usage information may not be tracked independently.
- Scaling individual functionalities can be difficult.
- Changes in one module may affect the entire application.

## 4. Proposed System

ScholarSphere uses a microservices-based architecture to provide separate services for different functionalities.

The proposed system includes:

- User authentication using JWT.
- Educational content management.
- User content-access verification.
- Usage tracking.
- Service registration and discovery using Eureka.
- Centralized request routing using API Gateway.

Each service can be developed and maintained independently.

## 5. Project Objectives

1. Develop a digital platform for managing educational content.
2. Implement secure user registration and authentication.
3. Manage content through an independent microservice.
4. Verify user permissions before providing content access.
5. Track user activities and content usage.
6. Implement service discovery using Eureka.
7. Configure API Gateway for centralized communication.
8. Improve modularity, maintainability, and scalability.

## 6. Functional Requirements

| ID | Requirement | Description |
|---|---|---|
| FR1 | User Registration | Allow users to register. |
| FR2 | User Login | Authenticate users and generate JWT tokens. |
| FR3 | Content Management | Store and retrieve educational content. |
| FR4 | Access Management | Verify whether a user can access content. |
| FR5 | Usage Tracking | Maintain usage-related information. |
| FR6 | Service Discovery | Register and discover microservices. |
| FR7 | API Gateway | Route client requests to appropriate services. |

## 7. Non-Functional Requirements

**Security**
- Use JWT-based authentication.
- Restrict protected API access to authorized users.
- Avoid exposing sensitive credentials.

**Scalability**
- Keep services independent.
- Allow individual services to be scaled when required.

**Maintainability**
- Separate functionalities into different services.
- Make individual services easier to update and maintain.

**Reliability**
- Use service discovery to locate registered services.
- Maintain clear communication between services.

**Performance**
- Route client requests through a centralized API Gateway.
- Keep service responsibilities focused.

## 8. System Architecture

```mermaid
flowchart TD
    A[Client / Postman] --> B[API Gateway :8080]
    B --> C[Auth Service :8081]
    B --> D[Content Service :8084]
    B --> E[Access Service :8083]
    B --> F[Usage Service :8085]
    D --> E
    D --> F
    C --> G[Eureka Server :8761]
    D --> G
    E --> G
    F --> G
    B --> G
```

Eureka provides service registration and discovery. The API Gateway acts as the central entry point for client requests.

## 9. Microservices Description

| Microservice | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service registration and discovery |
| Auth Service | 8081 | User registration, login, JWT authentication |
| Content Service | 8084 | Educational content management |
| Access Service | 8083 | User access permission verification |
| Usage Service | 8085 | Usage tracking |
| API Gateway | 8080 | Centralized routing |

## 10. Technologies Used

- **Programming Language:** Java 21
- **Framework:** Spring Boot
- **Microservices:** Spring Cloud
- **Service Discovery:** Netflix Eureka
- **API Gateway:** Spring Cloud Gateway
- **Authentication:** JSON Web Token (JWT)
- **Inter-service Communication:** OpenFeign
- **Database:** H2 Database (used in configured services)
- **API Testing:** Postman
- **Development Environment:** Eclipse IDE
- **Version Control:** Git and GitHub

## 11. API Testing

The application APIs are tested using Postman through the API Gateway.

Base URL:

`http://localhost:8080`

The following operations are included in the testing:

1. User registration.
2. User login and JWT token generation.
3. Retrieving educational content.
4. Checking user access permissions.
5. Viewing usage information.
6. Testing unauthorized access.

## 12. Digital Transformation and Innovation (DTI) Concepts

ScholarSphere applies the following digital transformation concepts:

**1. Microservices Architecture**

Breaks a large application into independent services, improving modularity and maintainability.

**2. Digital Content Management**

Provides a structured approach to managing and retrieving educational resources.

**3. Secure Digital Access**

Uses JWT authentication and access verification to protect resources.

**4. Service Discovery**

Uses Eureka to help services locate one another dynamically.

**5. API-Based Integration**

Uses API Gateway and service-to-service communication to integrate independent modules.

**6. Usage Tracking**

Maintains usage-related information that can support future analysis of content utilization.

## 13. Key Innovations

- Independent authentication, content, access, and usage services.
- Centralized API entry point.
- Dynamic service discovery.
- JWT-based authentication.
- Separate access-permission verification.
- Modular architecture that supports future expansion.

## 14. Future Enhancements

- Develop a user-friendly web frontend.
- Add advanced content search and filtering.
- Implement role-based access control.
- Add analytics dashboards for content usage.
- Deploy the application to a cloud platform.
- Introduce notifications and personalized recommendations.

## 15. Conclusion

ScholarSphere demonstrates how Service-Oriented Architecture and Microservices can be used to develop a digital knowledge management platform. By separating authentication, content management, access control, and usage tracking into independent services, the system provides a modular and maintainable solution.

The project demonstrates practical implementation of Spring Boot, Spring Cloud, Eureka, API Gateway, JWT authentication, and inter-service communication.

## 16. GitHub Repository

**Project Source Code:**

https://github.com/Hyndhavi153/ScholarSphere

