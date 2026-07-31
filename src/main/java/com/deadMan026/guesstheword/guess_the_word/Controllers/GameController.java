package com.deadMan026.guesstheword.guess_the_word.Controllers;

import com.deadMan026.guesstheword.guess_the_word.service.gameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class GameController {

    @Autowired
    gameService gameService;

    @GetMapping("/game-home")
    public String showGameHomePage(Model model) {
        String randomWord = gameService.toString();
        model.addAttribute("randomWord", randomWord);
        return "game-home-page";
    }
}
