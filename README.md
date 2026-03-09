<p align="center">
  <img src="assets/PlantTracker_Logo.png" width="200" alt="PlantTracker Logo">
</p>

# 🌿 Plant Tracker

A professional-grade backend application designed to monitor and manage plant care schedules. This system calculates watering needs based on specific intervals and tracks historical data to ensure optimal plant health.

---

## 🚀 Key Features

* **Inventory Management**: Track plants by name, species, and location.
* **Intelligent Logic**: Automated detection of thirsty plants by calculating the threshold between the last watering date and the required interval within the Service layer.
* **Flexible CLI**: Support for proactive data entry via command-line arguments, allowing quick updates without a GUI.
* **Persistent Storage**: Full integration with PostgreSQL for reliable, long-term data management.
* **Modern Java 21 Implementation**: Leveraging features like Records for immutable data carriers and Virtual Threads (Project Loom) for high-concurrency request handling.

## 🛠 Tech Stack

| Technology | Version / Tool |
| :--- | :--- |
| **Language** | Java 21 |
| **Framework** | Spring Boot 4.0.2 |
| **Database** | PostgreSQL |
| **ORM** | Hibernate 6 / Spring Data JPA |
| **Build Tool** | Gradle |
| **Utilities** | Lombok |



## 📋 Prerequisites

* **Java**: JDK 21 or higher
* **Database**: A running PostgreSQL instance
* **Build Tool**: Gradle (wrapper included)

## ⚙️ Setup & Installation

1. **Clone the repository**:
   ```bash
   git clone [https://github.com/natalie-adiv/plant-tracker.git](https://github.com/natalie-adiv/plant-tracker.git)
   cd plant-tracker
   ```
   
2. **Configure Database**:

   Update `src/main/resources/application.properties` with your credentials:   
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/your_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build and Run**:
   ```bash
   ./gradlew bootRun
   ```

## 💻 Usage

### Adding a Plant via CLI

You can add a plant proactively using command-line arguments. This mode initializes the database and shuts down gracefully after completion:

```bash
./gradlew bootRun --args="'Snake Plant' 'Sansevieria' 'Living Room' 14"
```


## 🏗️ Architecture & Design Patterns

The project is built with **Clean Architecture** principles, ensuring a strict separation of concerns and high maintainability:

* **Controller Layer**: RESTful endpoints with structured Request/Response DTOs.
* **Service Layer**: Encapsulates core business logic. A key architectural decision was to handle date calculations within Java to ensure **Database Portability** and avoid vendor lock-in.
* **Repository Layer**: Leverages **Spring Data JPA** for robust data access.


## 🧪 Quality Assurance

* **Unit Testing**: Implementation of JUnit 5 and Mockito for service layer logic.
* **Integration Testing**: Using Testcontainers to validate PostgreSQL interactions.


## 🔮 Future Enhancements

* **Machine Learning Integration**: Implementing predictive models to forecast plant health and environmental needs based on historical data.
* **REST API Expansion**: Adding endpoints for full CRUD operations and image uploads.

## 🎓 Academic Connection
As part of my MSc in Machine Learning, I plan to integrate a predictive model that analyzes historical watering data and environmental factors to generate a Personalized Care Score for each plant species.