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

        //just printing the word
        System.out.println("\nGuessed Char: " + guessedChar);
        //getting the random word
        String randomWord = gameService.toString();

        //initial guessed char when application starts = null, so that gives error
        if(guessedChar != null) {
            gameService.addGuess(guessedChar.charAt(0));
            randomWord = gameService.toString();
        }
        model.addAttribute("randomWord", randomWord);



        return "game-home-page";
    }
}
