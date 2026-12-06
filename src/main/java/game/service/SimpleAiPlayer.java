package game.service;

import game.interfaces.GameRules;
import game.interfaces.Player;
import game.interfaces.WordDictionary;
import game.model.GuessResult;
import java.util.List;

public class SimpleAiPlayer implements Player {
    private WordDictionary dictionary;
    private GameRules rules;

    public SimpleAiPlayer(WordDictionary dictionary, GameRules rules) {
        this.dictionary = dictionary;
        this.rules = rules;
    }

    @Override
    public String makeGuess(List<GuessResult> history, int wordLength) {
        for (String candidate : dictionary.getWords()) {
            if (candidate.length() == wordLength && fits(candidate, history)) {
                return candidate;
            }
        }
        return null;
    }

    private boolean fits(String candidate, List<GuessResult> history) {
        for (GuessResult past : history) {
            GuessResult check = rules.evaluateGuess(candidate, past.getWord());
            if (!check.getStatuses().equals(past.getStatuses())) {
                return false;
            }
        }
        return true;
    }
}
