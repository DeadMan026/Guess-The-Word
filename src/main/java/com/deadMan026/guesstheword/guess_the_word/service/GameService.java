package com.deadMan026.guesstheword.guess_the_word.service;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class GameService
{

    private static final int MAX_TRIES = 5;
    private int remainingTries = MAX_TRIES;


    private String[] words = {"apple", "banana", "computer", "elephant", "mountain", "football", "diamond", "library", "sunshine", "chocolate", "airplane", "hospital", "keyboard", "triangle", "adventure", "umbrella", "backpack", "calendar", "fireworks", "telephone"};
    private char[] allCharactersOfTheWord;
    Random rand = new Random();
    private String randomlyChosenWord = null;

    public GameService() {
        randomlyChosenWord = words[rand.nextInt(words.length)];
        allCharactersOfTheWord = new char[randomlyChosenWord.length()];
        System.out.println("Randomly chosen word: " + randomlyChosenWord);

    }

    @Override
    public String getMaskedWord() {

        String returnString = "";

        for(char c : allCharactersOfTheWord) {
            if(c == '\u0000'){
                returnString = returnString + "_";
            } else {
                returnString = returnString + c;
            }
            returnString = returnString + " ";
        }

        return returnString;
    }

    public void processGuess(String guessedCharacter) {

        if(guessedCharacter == null || guessedCharacter.trim().length() != 1) {
            throw new IllegalArgumentException("Guess must contain exactly one character");
        }

        char guessedChar = guessedCharacter.trim().toLowerCase().charAt(0);
        if(!Character.isLetter(guessedChar)) {
            throw new IllegalArgumentException("Guess must be a letter");
        }

        boolean isGuessedCorrect = false;

        for (int i = 0; i < randomlyChosenWord.length(); i++) {
            if(randomlyChosenWord.charAt(i) == guessedChar) {
                allCharactersOfTheWord[i] = guessedChar;
                isGuessedCorrect = true;
            }
        }

        if(!isGuessedCorrect && remainingTries > 0) {
            remainingTries--;
        }

    }

   public int getRemainingTries() {
        return remainingTries;
    }
}
