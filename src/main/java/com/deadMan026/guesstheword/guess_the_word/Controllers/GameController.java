package com.deadMan026.guesstheword.guess_the_word.Controllers;

import com.deadMan026.guesstheword.guess_the_word.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class GameController {

    @Autowired
    GameService gameService;


    @GetMapping("/game-home")
    public String showGameHomePage(@RequestParam(value = "guessedChar", required = false) String guessedChar, Model model) {

        //getting the random word
        String randomWord = gameService.getMaskedWord();

        //initial guessed char when application starts = null, so that gives error
        if(guessedChar != null) {
            String normalizedGuessedChar = guessedChar.trim().toLowerCase();

            if (normalizedGuessedChar.isEmpty()) {
                model.addAttribute("errorMessage", "please enter a guessed character");
            } else if (normalizedGuessedChar.length() != 1) {
                model.addAttribute("errorMessage", "please enter exactly one character");
            } else if (!Character.isLetter(normalizedGuessedChar.charAt(0))) {
                model.addAttribute("errorMessage", "please enter a letter only");
            } else {

                System.out.println("\nGuessed Char: " + guessedChar);
                // get the guessed word, check if correct and add it-> get the current populated random word

                // processGuess validates the guess and reduce the tries if the guess is wrong
                gameService.processGuess(normalizedGuessedChar);
                randomWord = gameService.getMaskedWord();


            }
        }

        System.out.println("\nRemaining tries: "+gameService.getRemainingTries());

        //sending the current random word after guessing and remaining tries to the browser
        model.addAttribute("randomWord", randomWord);
        model.addAttribute("triesLeft", gameService.getRemainingTries());

        return "game-home-page";
    }
}
