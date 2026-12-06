package game.service;

import game.interfaces.GameRules;
import game.model.GuessResult;
import game.model.LetterStatus;
import java.util.ArrayList;
import java.util.List;

public class StandardWordleRules implements GameRules {

    @Override
    public boolean isValidLength(String guess, String secretWord) {
        return guess.length() == secretWord.length();
    }

    @Override
    public GuessResult evaluateGuess(String secretWord, String guess) {
        List<LetterStatus> statuses = new ArrayList<LetterStatus>();
        boolean[] used = new boolean[secretWord.length()];

        for (int i = 0; i < guess.length(); i++) {
            if (guess.charAt(i) == secretWord.charAt(i)) {
                statuses.add(LetterStatus.EXACT);
                used[i] = true;
            } else {
                statuses.add(LetterStatus.NOT_GUESSED);
            }
        }

        for (int i = 0; i < guess.length(); i++) {
            if (statuses.get(i) == LetterStatus.EXACT) {
                continue;
            }
            for (int j = 0; j < secretWord.length(); j++) {
                if (!used[j] && guess.charAt(i) == secretWord.charAt(j)) {
                    statuses.set(i, LetterStatus.PARTIAL);
                    used[j] = true;
                    break;
                }
            }
        }

        return new GuessResult(guess, statuses);
    }

    @Override
    public boolean isWordGuessed(GuessResult result) {
        for (LetterStatus status : result.getStatuses()) {
            if (status != LetterStatus.EXACT) {
                return false;
            }
        }
        return true;
    }
}
