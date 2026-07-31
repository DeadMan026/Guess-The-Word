package com.deadMan026.guesstheword.guess_the_word.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class gameService
{
    String[] words = {"apple", "banana", "computer", "elephant", "mountain", "football", "diamond", "library", "sunshine", "chocolate", "airplane", "hospital", "keyboard", "triangle", "adventure", "umbrella", "backpack", "calendar", "fireworks", "telephone"};
    Random rand = new Random();

    public String toString() {
        return words[rand.nextInt(words.length)];
    }
}
