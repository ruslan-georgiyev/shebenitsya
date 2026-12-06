package game.service;

import game.interfaces.GameBoard;
import game.interfaces.GameRules;
import game.model.GameStatus;
import game.model.GuessResult;
import java.util.ArrayList;
import java.util.List;

public class DefaultGameBoard implements GameBoard {
    private GameRules rules;
    private List<GuessResult> attempts = new ArrayList<GuessResult>();
    private int maxAttempts;
    private GameStatus status = GameStatus.IN_PROGRESS;

    public DefaultGameBoard(GameRules rules) {
        this.rules = rules;
    }

    @Override
    public void initialize(String secretWord, int maxAttempts) {
        this.maxAttempts = maxAttempts;
        attempts.clear();
        status = GameStatus.IN_PROGRESS;
    }

    @Override
    public void addAttempt(GuessResult result) {
        if (status != GameStatus.IN_PROGRESS) {
            return;
        }
        attempts.add(result);
        if (rules.isWordGuessed(result)) {
            status = GameStatus.WON;
        } else if (attempts.size() >= maxAttempts) {
            status = GameStatus.LOST;
        }
    }

    @Override
    public List<GuessResult> getAttempts() {
        return new ArrayList<GuessResult>(attempts);
    }

    @Override
    public int getRemainingAttempts() {
        return maxAttempts - attempts.size();
    }

    @Override
    public GameStatus getStatus() {
        return status;
    }
}
