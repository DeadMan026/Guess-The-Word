# Guess the Word

A small Spring Boot web application built as a practical exercise in Spring MVC, dependency injection, service-layer design, and Thymeleaf server-side rendering. The application presents a hidden word and lets the player reveal it one character at a time.

## Current status

The core guessing flow is working. When the `GameService` bean is created, it selects one word at random from an in-memory list and initializes a masked representation of that word. The controller renders the current state, accepts a character through a Thymeleaf form, and delegates guess processing to the service.

A correct character reveals every matching occurrence. An incorrect character reduces the remaining attempts, which start at five. Once the count reaches zero, the page disables the input controls and displays a browser-side game-over modal.

The game state currently belongs to the Spring singleton `GameService`. As a result, the selected word, revealed characters, and remaining attempts are shared by every user and browser session. A later iteration will move this state to a user- or session-specific scope.

## Features

- Selects a random word from an in-memory dictionary of 20 words
- Displays the word as `_` placeholders with spaces between characters
- Accepts guesses through a Thymeleaf form using a GET request
- Reveals all occurrences of a correctly guessed character
- Starts each application instance with five attempts
- Decreases the attempt count only for incorrect guesses
- Validates blank, multi-character, and non-letter input in the browser, controller, and service
- Displays the current number of remaining attempts
- Disables further input and shows a game-over modal when attempts reach zero
- Separates request handling in `GameController` from game logic in `GameService`

## Not implemented yet

- Complete win/loss state handling when the word is fully revealed
- Dedicated feedback for an incorrect guess
- A **Play Again** action that starts a new round without restarting the application
- User accounts, persistent scores, or a database-backed dictionary
- Difficulty levels and a larger word list
- Dedicated styling and responsive layout

## Technologies

- Java 17
- Spring Boot 4.1.0
- Spring MVC
- Thymeleaf
- Maven

## Project structure

```text
src/
|-- main/
|   |-- java/com/deadMan026/guesstheword/guess_the_word/
|   |   |-- Controllers/GameController.java
|   |   |-- service/GameService.java
|   |   `-- GuessTheWordApplication.java
|   `-- resources/
|       |-- templates/game-home-page.html
|       `-- application.properties
`-- test/
    `-- java/.../GuessTheWordApplicationTests.java
```

## Run locally

Clone the repository and enter the project directory:

```bash
git clone https://github.com/DeadMan026/Guess-The-Word.git
cd Guess-The-Word
```

Start the application with the Maven Wrapper.

macOS/Linux:

```bash
./mvnw spring-boot:run
```

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Open [http://localhost:8080/game-home](http://localhost:8080/game-home).

## Run tests

macOS/Linux:

```bash
./mvnw test
```

Windows PowerShell:

```powershell
.\mvnw.cmd test
```

## Implementation notes

- The word is selected when `GameService` is initialized, so restarting the application starts a new round.
- The controller treats `guessedChar` as optional because the first request loads the page before the form is submitted.
- Input is trimmed and normalized to lowercase before validation and processing.
- The controller passes `randomWord` and `triesLeft` to the Thymeleaf template. The template uses `triesLeft` in its JavaScript game-over check.
- Guesses and all other game state are held in memory and are lost when the application stops.
- The current singleton service design means concurrent users do not have independent games.

## Author

**Souvik Sinha**

GitHub: [DeadMan026](https://github.com/DeadMan026)
