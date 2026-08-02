# 🎮 Guess The Word

A Spring Boot web application that recreates the classic **Guess The Word** game using **Spring MVC** and **Thymeleaf**.

The goal of this project is to learn Spring Boot by building a complete web application from scratch while following the MVC architecture. Rather than focusing only on the final game, the project is being developed incrementally to explore controllers, services, dependency injection, server-side rendering, and application design.

> **Current Status:** 🚧 Work in Progress

---

## Current Features

- Random word generation from an internal word list
- Spring MVC architecture using Controller and Service layers
- Dynamic rendering with Thymeleaf
- Displays a randomly selected word on the home page
- Basic game interface for future gameplay

---

## Planned Features

- Hidden letters displayed using placeholders (`_ _ _ _`)
- Character-by-character guessing
- Correct and incorrect guess handling
- Limited number of attempts
- Win/Loss detection
- Restart game functionality
- Multiple difficulty levels
- Larger word dictionary
- Score tracking
- Improved UI and animations

---

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Thymeleaf
- Maven

---

## Project Structure

```
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   └── GuessTheWordApplication
│   │
│   └── resources
│       ├── templates
│       ├── static
│       └── application.properties
```

---

## Running the Project

Clone the repository:

```bash
git clone https://github.com/DeadMan026/guess-the-word.git
```

Navigate to the project directory:

```bash
cd guess-the-word
```

Run the application:

```bash
./mvnw spring-boot:run
```

or on Windows:

```bash
mvnw.cmd spring-boot:run
```

Open your browser:

```
http://localhost:8080/game-home
```

---

## Learning Objectives

This project is primarily a learning exercise to understand:

- Spring Boot project structure
- Spring MVC architecture
- Controllers and request mapping
- Dependency Injection
- Service layer design
- Thymeleaf template rendering
- Building a complete web application incrementally

---

## Future Scope

As the project evolves, additional features such as user authentication, persistent scoreboards, categorized word lists, database integration, and REST APIs may be added.

---

## Author

**Souvik Sinha**

GitHub: https://github.com/DeadMan026
