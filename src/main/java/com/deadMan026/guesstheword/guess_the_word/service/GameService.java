package com.deadMan026.guesstheword.guess_the_word.service;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class GameService
{
    private String[] words = {"apple", "banana", "computer", "elephant", "mountain", "football", "diamond", "library", "sunshine", "chocolate", "airplane", "hospital", "keyboard", "triangle", "adventure", "umbrella", "backpack", "calendar", "fireworks", "telephone"};
    private char[] allCharactersOfTheWord;
    Random rand = new Random();

    public GameService() {

        String randomlyChosenWord = words[rand.nextInt(words.length)];
        allCharactersOfTheWord = new char[randomlyChosenWord.length()];

    }

    @Override
    public String toString() {

        String returnString = "";

        for(char c : allCharactersOfTheWord) {
            if(c == '\u0000'){
                returnString = returnString + "_";
            }
            returnString = returnString + " ";
        }


        return returnString;
    }
}
