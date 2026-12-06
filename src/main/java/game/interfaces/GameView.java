package game.interfaces;

import game.model.GameStatus;
import game.model.GuessResult;
import java.util.List;

public interface GameView {
    void displayBoard(List<GuessResult> attempts, int remainingAttempts);
    void displayError(String message);
    void displayGameResult(GameStatus status, String secretWord);
}
