☕ Coffee Barista — Mood-Based Coffee Recommendations

Your mood. Your coffee. Matched from the MySQL menu.

🎯 MAIN LEARNING AGENDA: SPRING BOOT + MYSQL

This project demonstrates a complete web flow from a JavaScript frontend to a Spring Boot REST API and a MySQL database.

Users choose their mood and temperature preference. The backend validates those inputs, finds a matching coffee in MySQL, and returns its details and a mood-specific reason.

⸻

🎯 1. What Will You Learn?

You will learn:

* How a frontend calls a Spring Boot REST API.
* How to validate request parameters and return useful errors.
* How Spring Data JPA retrieves coffee items from MySQL.
* How to build mood- and temperature-based recommendations.
* How to expose create, read, update, and delete endpoints.

☕ 2. What Are We Building?

Coffee Barista recommends an item from its MySQL coffee menu.

Users select their mood and coffee temperature preference. The application returns the matching coffee's name, description, price, temperature, and reason.

Example inputs:

* Sleepy + Hot
* Happy + Cold
* Stressed + Any
* Energetic + Cold

🧠 3. Application Architecture

       USER INPUT
     Mood + Temperature
             |
             v
          FRONTEND
       HTML + JavaScript
             |
             v
         SPRING BOOT
       REST CONTROLLER
             |
             v
        RECOMMENDATION
          SERVICE
             |
             v
        SPRING DATA JPA
             |
             v
           MYSQL
             |
             v
       COFFEE DETAILS
             |
             v
       FRONTEND DISPLAY

🛠️ 4. Technology Stack

Technology	Purpose
Java 24	Backend programming
Spring Boot 4.2.0	Application framework
Spring Data JPA	Database persistence
MySQL	Coffee menu storage
Maven	Dependency management
HTML, CSS, JavaScript	Frontend
REST API	Frontend-backend communication

💻 5. Prerequisites

You need:

* macOS or Windows laptop
* Java JDK 21 or later
* Git
* VS Code or IntelliJ IDEA
* MySQL Server

No Node.js, Python or Docker is required.

🚀 6. Getting Started

Step 1 — Clone the Repository

git clone https://github.com/BytesofSurajm/coffee-barista.git
cd coffee-barista

Step 2 — Ensure MySQL is running

Check the connection URL, username, and password in `src/main/resources/application.properties`.

Step 3 — Create the MySQL Database

Create the database once in MySQL:

```sql
CREATE DATABASE coffeeDB;
```

The application uses `jdbc:mysql://localhost:3306/coffeeDB`, creates or updates the `coffees` table, and inserts a starter menu when the table is empty.

Step 4 — Run the Application

macOS

chmod +x mvnw
./mvnw spring-boot:run

Windows — PowerShell

.\mvnw.cmd spring-boot:run

Wait until Spring Boot starts successfully. Keep the terminal running.

Step 5 — Open the Application

Visit:

http://localhost:8081/

Select your mood, choose a temperature preference and click Brew My Coffee.

Your coffee menu is ready! ☕

The API listens on port 8081. Coffee menu CRUD endpoints are:

| Method | Endpoint | Purpose |
| --- | --- | --- |
| GET | `/api/coffees` | List coffee items |
| GET | `/api/coffees/{id}` | Get one item |
| POST | `/api/coffees` | Create an item |
| PUT | `/api/coffees/{id}` | Replace an item's fields |
| DELETE | `/api/coffees/{id}` | Delete an item |

The Brew page calls `GET /coffee?mood=sleepy&temperature=hot`. Supported moods are `sleepy`, `happy`, `stressed`, `bored`, `energetic`, and `focused`; supported temperatures are `hot`, `cold`, and `any`. The response contains the selected coffee details and a mood-specific reason.

Send `name`, `description`, `price`, and `type` as JSON for POST and PUT. Add `mood` to make the item eligible for mood-specific recommendations. For example:

```json
{
  "name": "Filter Coffee",
  "description": "South Indian filter coffee",
  "price": 120.00,
  "type": "hot",
  "mood": "sleepy"
}
```

🔍 7. Explore the recommendation flow

The page sends mood and temperature to `GET /coffee`. `CoffeeController` delegates to `CoffeeRecommendationService`, which validates the values and retrieves matching `CoffeeItem` records through `CoffeeItemRepository`. The API returns the selected coffee details and a mood-specific reason as JSON.

Coffee items can be managed through the `/api/coffees` CRUD endpoints. Each item has a name, description, price, type (`hot`, `cold`, or `any`), and mood (`sleepy`, `happy`, `stressed`, `bored`, `energetic`, `focused`, or `any`).

🧪 8. Hands-On MySQL Challenges

After successfully running the application, try these:

Challenge	Learning Concept
Add a mood to the menu	Database-backed matching
Add more mood choices	Input validation and queries
Add pagination to the menu	Spring Data JPA
Add menu search	REST API design
Add a coffee image	Frontend rendering

📚 9. Learning Outcomes

By completing this project, you will understand:

1. Spring Boot REST APIs.
2. Spring Data JPA and MySQL persistence.
3. CRUD operations.
4. Request validation and error responses.
5. Connecting a JavaScript frontend to a backend.
6. Building database-driven recommendations.

📁 10. Project Structure

coffee-barista/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/demo/coffee/
│       │       ├── CoffeeBaristaApplication.java
│       │       ├── CoffeeController.java
│       │       ├── CoffeeItem.java
│       │       ├── CoffeeItemController.java
│       │       ├── CoffeeItemRepository.java
│       │       ├── CoffeeMenuInitializer.java
│       │       └── CoffeeRecommendationService.java
│       │
│       └── resources/
│           ├── application.properties
│           └── static/
│               └── index.html
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md

🐛 11. Common Issues

Issue	What to Check
Java not recognised	Check Java 21 or later installation
MySQL connection error	Check that MySQL is running and the URL, username, and password are correct
Port 8081 occupied	Check which application is using the port
Application not opening	Check Spring Boot startup logs
No coffee matches	Check that the MySQL menu has an item with the selected mood and temperature

🌟 12. Where Can You Go Next?

The backend and database patterns explored here can be applied to:

* AI chatbots
* Document question-answering systems
* AI research assistants
* Intelligent business applications
* Customer support assistants
* AI-powered recommendation systems

Coffee Barista is just the beginning!

⸻

☕ Final Thought

Learn how to build complete applications where a frontend, REST API, and database work together.

Explore the code. Add menu items. Build something of your own.

Build with Java, Spring Boot, and MySQL. 🚀

⸻

Project: Coffee Barista
Main Learning Agenda: Spring Boot + MySQL
Backend: Java + Spring Boot
Repository: https://github.com/BytesofSurajm/coffee-barista