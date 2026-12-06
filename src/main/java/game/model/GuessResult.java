package game.model;

import game.model.LetterStatus;
import game.model.GameStatus;
import java.util.List;

public class GuessResult {
    private String word;
    private List<LetterStatus> statuses;
    public GuessResult(String word, List<LetterStatus> statuses) {
        this.word = word;
        this.statuses = statuses;
    }
    public String getWord() {
        return word;
    }
    public List<LetterStatus> getStatuses() {
        return statuses;
    }
}
