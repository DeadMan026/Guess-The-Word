# Guess The Word

A small Spring Boot web application for learning Spring MVC, dependency injection, and Thymeleaf while building a character-by-character word guessing game.

## Current status

The application is a work in progress. On each application start, the service chooses one word from an in-memory list and displays its letters as hidden placeholders. A submitted character reveals every matching occurrence in the word.

## Current features

- Random word selection from an in-memory list of 20 words
- Hidden word display using `_` placeholders
- Character guess submission through a Thymeleaf form
- Reveals all occurrences of a correctly guessed character
- Spring MVC controller and service-layer separation
- Server-side HTML rendering with Thymeleaf

## Not implemented yet

- Incorrect-guess feedback
- Attempt limits
- Win/loss detection
- Restarting a game without restarting the application
- Persistent scores or users
- Difficulty levels and a larger word dictionary
- Dedicated styling and responsive UI

## Technologies

- Java 17
- Spring Boot 4.1.0
- Spring MVC
- Thymeleaf
- Maven

## Project structure

```text
src/
├── main/
│   ├── java/com/deadMan026/guesstheword/guess_the_word/
│   │   ├── Controllers/GameController.java
│   │   ├── service/GameService.java
│   │   └── GuessTheWordApplication.java
│   └── resources/
│       ├── templates/game-home-page.html
│       └── application.properties
└── test/
    └── java/.../GuessTheWordApplicationTests.java
```

## Run locally

Clone the repository and enter the project directory:

```bash
git clone https://github.com/DeadMan026/Guess-The-Word.git
cd Guess-The-Word
```

Run the application with Maven Wrapper.

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Open [http://localhost:8080/game-home](http://localhost:8080/game-home) in a browser.

## Run tests

macOS/Linux:

```bash
./mvnw test
```

Windows:

```powershell
.\mvnw.cmd test
```

## Notes

- The selected word is created when the `GameService` bean is initialized, so restarting the application starts a new game.
- The `guessedChar` request parameter is optional because the first page request is made before the form has been submitted.
- Guesses are currently held only in memory.

## Author

**Souvik Sinha**

GitHub: [DeadMan026](https://github.com/DeadMan026)
