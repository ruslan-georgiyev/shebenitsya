package game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import game.interfaces.GameBoard;
import game.interfaces.GameRules;
import game.model.GameStatus;
import game.model.GuessResult;
import game.model.LetterStatus;
import game.service.DefaultGameBoard;
import game.service.StandardWordleRules;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class GameLogicTest {
    private GameRules rules = new StandardWordleRules();

    // E - точно, P - частково, N - не вгадано
    private String statusesAsText(String secretWord, String guess) {
        String text = "";
        for (LetterStatus status : rules.evaluateGuess(secretWord, guess).getStatuses()) {
            if (status == LetterStatus.EXACT) {
                text = text + "E";
            } else if (status == LetterStatus.PARTIAL) {
                text = text + "P";
            } else {
                text = text + "N";
            }
        }
        return text;
    }

    @Test
    public void evaluatesExactPartialAndMissingLetters() {
        assertEquals("ENPNN", statusesAsText("apple", "axlxx"));
    }

    @Test
    public void countsRepeatedLettersOnlyAsManyTimesAsInSecret() {
        // У "apple" одна l: друга l у спробі не отримує PARTIAL
        assertEquals("PNNNN", statusesAsText("apple", "llxxx"));
        // Точний збіг має пріоритет над частковим
        assertEquals("NNNEN", statusesAsText("apple", "xxllx"));
    }

    @Test
    public void validatesGuessLength() {
        assertTrue(rules.isValidLength("table", "apple"));
        assertFalse(rules.isValidLength("tree", "apple"));
    }

    @Test
    public void guessingOnLastAttemptWins() {
        GameBoard board = new DefaultGameBoard(rules);
        board.initialize("apple", 2);

        board.addAttempt(rules.evaluateGuess("apple", "table"));
        assertEquals(GameStatus.IN_PROGRESS, board.getStatus());

        board.addAttempt(rules.evaluateGuess("apple", "apple"));
        assertEquals(GameStatus.WON, board.getStatus());
        assertEquals(0, board.getRemainingAttempts());
    }

    @Test
    public void runningOutOfAttemptsLosesAndBlocksNewMoves() {
        GameBoard board = new DefaultGameBoard(rules);
        board.initialize("apple", 1);

        board.addAttempt(rules.evaluateGuess("apple", "table"));
        board.addAttempt(rules.evaluateGuess("apple", "apple"));

        assertEquals(GameStatus.LOST, board.getStatus());
        List<GuessResult> attempts = new ArrayList<GuessResult>(board.getAttempts());
        assertEquals(1, attempts.size());
    }
}
