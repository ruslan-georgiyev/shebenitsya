package game.interfaces;

import game.model.GuessResult;

public interface GameRules {
    boolean isValidLength(String guess, String secretWord);
    GuessResult evaluateGuess(String secretWord, String guess);
    boolean isWordGuessed(GuessResult result);
}
