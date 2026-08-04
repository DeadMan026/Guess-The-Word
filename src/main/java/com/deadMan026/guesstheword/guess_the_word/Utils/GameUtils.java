package com.deadMan026.guesstheword.guess_the_word.Utils;

import org.springframework.stereotype.Component;

@Component
public class GameUtils {
    private int MAX_TRIES = 5;

    public void reduceTries() {
        if (MAX_TRIES > 0) {
            MAX_TRIES--;
        }
    }

    public int  remainingTries() {
        return MAX_TRIES;
    }
}
