# Digital Twin Engine

## 1. Introduction

This project is a Digital Twin Backend System developed using Java and Spring Boot.

A Digital Twin is a software representation of a real-world physical entity such as a room, machine, sensor, or device.
The system maintains both the current state and the historical sensor data of these entities.

This project focuses on backend system design, data processing, persistence, and visualization.

---

## 2. Purpose of the Project

In real-world systems such as smart buildings, factories, airports, and IoT platforms:

- Sensors continuously send data
- Systems must process updates in real time
- The latest state must always be available
- Historical data must be stored for analysis
- Data should not be lost after server restarts

This project demonstrates how such requirements can be implemented using Java and Spring Boot.

---

## 3. What the System Does

The system allows users to:

1. Create a digital twin for a physical entity
2. Send sensor data to the digital twin
3. Maintain the current state in memory
4. Store historical sensor data in a database
5. Access data through REST APIs
6. Visualize live and historical data using a web interface

---

## 4. Architecture Overview

User (Browser / Postman)
        |
        v
Spring Boot REST API
        |
        v
Digital Twin Engine
        |
        v
H2 Database (Persistent History Storage)

---

## 5. Technology Stack

- Java 24
- Spring Boot
- Spring Data JPA
- H2 Database (file-based, persistent)
- REST APIs
- HTML and JavaScript
- Chart.js for data visualization
- Java Virtual Threads for concurrency

---

## 6. How to Run the Project

### Prerequisites

- Java 21 or higher
- Apache Maven
- 
## How This Spring Boot Project Was Generated

This project was created using **Spring Initializr**, which is the official tool provided by Spring to generate Spring Boot projects.

Spring Initializr helps in creating a ready-to-use project structure with the required dependencies.

---

### Step 1: Open Spring Initializr

Open a browser and go to:

https://start.spring.io

---

### Step 2: Select Project Configuration

Choose the following options:

- Project: **Maven**
- Language: **Java**
- Spring Boot: (default version)
- Project Metadata:
  - Group: `engine`
  - Artifact: `digital-twin-api`
  - Name: `digital-twin-api`
  - Packaging: **Jar**
  - Java Version: **21 or higher**

---

### Step 3: Select Dependencies

Add the following dependencies:

- **Spring Web**  
  (for building REST APIs)

- **Spring Data JPA**  
  (for database interaction)

- **H2 Database**  
  (for in-memory / file-based database)

These dependencies are required for:
- REST API development
- Database persistence
- Data storage and retrieval

---

### Step 4: Generate the Project

Click the **Generate** button.

A ZIP file will be downloaded.

---

### Step 5: Extract and Open the Project

1. Extract the downloaded ZIP file
2. Open the project folder in an IDE (VS Code, IntelliJ, etc.)
3. The generated project already contains:
   - `pom.xml`
   - `src/main/java`
   - `src/main/resources`

---

### Step 6: Add Application Code

After generating the base project:
- Controllers were added for REST APIs
- Core logic was implemented for digital twin management
- Database entities and repositories were created
- A simple web UI was added in `src/main/resources/static`

### Steps 7

mvn clean
mvn spring-boot:run

After the application starts successfully, open a browser and go to:

http://localhost:8080

---

## 7. How to Test Using Postman

### Create a Digital Twin

POST http://localhost:8080/api/twin

Body:
{
  "type": "temp",
  "location": "room1"
}

Save the returned UUID.

---

### Send Sensor Data

POST http://localhost:8080/api/twin/{UUID}/event

Body:
{
  "temperature": 30
}

Send multiple requests with different values.

---

### Get Current State

GET http://localhost:8080/api/twin/{UUID}

---

### Get History

GET http://localhost:8080/api/twin/{UUID}/history

---

## 8. Web UI

Open:
http://localhost:8080

Paste the Twin ID and click Get Twin State to see live data and charts.

---

## 9. Data Persistence

Sensor history is stored in an H2 database and survives server restarts.

H2 Console:
http://localhost:8080/h2

JDBC URL:
jdbc:h2:file:./data/digital_twin_db

---

## 10. Error Handling

Invalid requests return clear error messages instead of crashing the system.

---

## 11. Conclusion

This project provides a complete example of how a digital twin backend system can be built using Java and Spring Boot.
