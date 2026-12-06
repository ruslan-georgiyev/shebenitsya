package game.interfaces;

import game.model.GameStatus;
import game.model.GuessResult;
import java.util.List;

public interface GameBoard {
    void initialize(String secretWord, int maxAttempts);
    void addAttempt(GuessResult result);
    List<GuessResult> getAttempts();
    int getRemainingAttempts();
    GameStatus getStatus();
}
