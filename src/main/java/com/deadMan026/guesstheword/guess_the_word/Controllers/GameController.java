package com.deadMan026.guesstheword.guess_the_word.Controllers;

import com.deadMan026.guesstheword.guess_the_word.Utils.GameUtils;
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

    @Autowired
    GameUtils gameUtils;

    @GetMapping("/game-home")
    public String showGameHomePage(@RequestParam(value = "guessedChar", required = false) String guessedChar, Model model) {

        //getting the random word
        String randomWord = gameService.toString();

        //initial guessed char when application starts = null, so that gives error
        if(guessedChar != null) {
            // just printing the word
            System.out.println("\nGuessed Char: " + guessedChar);
            // get the guessed word, check if correct and add it-> get the current populated random word
            boolean isGuessedCorrect =  gameService.addGuess(guessedChar.charAt(0));
            randomWord = gameService.toString();
            // if the guessed word is false ->  reduce the remaining tries to guess
            if(!isGuessedCorrect){
                gameUtils.reduceTries();
            }
        }
        System.out.println("\nRemaining tries: "+gameUtils.remainingTries());

        model.addAttribute("randomWord", randomWord);
        model.addAttribute("triesLeft", gameUtils.remainingTries());



        return "game-home-page";
    }
}
