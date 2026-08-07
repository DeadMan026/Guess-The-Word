# Guess The Word

A small Spring Boot web application for learning Spring MVC, dependency injection, and Thymeleaf while building a character-by-character word guessing game.

## Current status

The application is a work in progress. On each application start, the `GameService` chooses one word from an in-memory list and displays its letters as hidden placeholders. A submitted character reveals every matching occurrence in the word. Incorrect guesses reduce the number of remaining attempts, and the page disables further guesses and displays a game-over modal when all attempts are used.

Game state is currently application-wide and stored in the Spring singleton `GameService`. It is not session-scoped or user-specific, so all users share the same selected word, revealed letters, and remaining attempts. This will be replaced with user- or session-specific game state in a later update.

## Current features

- Random word selection from an in-memory list of 20 words
- Hidden word display using `_` placeholders
- Character guess submission through a Thymeleaf form
- Reveals all occurrences of a correctly guessed character
- Starts each game with five attempts
- Decreases the remaining attempts after an incorrect guess
- Validates blank, multi-character, and non-letter guesses
- Displays the remaining attempts on the game page
- Disables the guessing form when no attempts remain
- Shows a browser-side game-over modal
- Spring MVC controller and service-layer separation
- Keeps guess processing and attempt tracking in the service layer
- Server-side HTML rendering with Thymeleaf

## Not implemented yet

- Complete win/loss state handling
- Detailed feedback for incorrect guesses
- A **Play Again** button and restarting a game without restarting the application (planned for a later update)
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

- The selected word is created when the `GameService` bean is initialized, so restarting the application starts a new game. A Play Again option will be implemented later to start a new game from the UI.
- Each application instance starts with five remaining attempts. Incorrect guesses reduce this count through `GameService`.
- The `guessedChar` request parameter is optional because the first page request is made before the form has been submitted.
- Blank, multi-character, and non-letter guesses are rejected before they are processed. The HTML form provides immediate browser-side validation, while the controller and service validate requests on the server.
- `triesLeft` is passed from the controller to the Thymeleaf template and used by the page’s JavaScript game-over check.
- Guesses are currently held only in memory.
- Because `GameService` is a Spring singleton, the in-memory game state is shared across all users and browser sessions.
- Current limitation: there is no Play Again button yet; restart the application to begin a new round.

## Author

**Souvik Sinha**

GitHub: [DeadMan026](https://github.com/DeadMan026)
