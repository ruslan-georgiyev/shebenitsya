package game.interfaces;

import game.model.GuessResult;
import java.util.List;

public interface Player {
    String makeGuess(List<GuessResult> history, int wordLength);
}
