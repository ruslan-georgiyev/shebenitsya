package game;

import static org.junit.jupiter.api.Assertions.assertEquals;

import game.interfaces.AttemptLimit;
import game.interfaces.GameBoard;
import game.interfaces.GameRules;
import game.interfaces.GameView;
import game.interfaces.Player;
import game.interfaces.WordDictionary;
import game.model.GameStatus;
import game.model.GuessResult;
import game.service.DefaultGameBoard;
import game.service.SimpleAiPlayer;
import game.service.StandardWordleRules;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

// Гра перевіряється без консолі та Scanner: замість них тестові класи
public class GameControllerTest {

    private static class FakeDictionary implements WordDictionary {
        private List<String> words = Arrays.asList("table", "angle", "apple");

        public String getRandomWord() {
            return "apple";
        }

        public boolean contains(String word) {
            return words.contains(word);
        }

        public List<String> getWords() {
            return words;
        }
    }

    private static class FixedLimit implements AttemptLimit {
        public int getMaxAttempts() {
            return 3;
        }
    }

    private static class ScriptedPlayer implements Player {
        private String[] guesses;
        private int next = 0;

        ScriptedPlayer(String[] guesses) {
            this.guesses = guesses;
        }

        public String makeGuess(List<GuessResult> history, int wordLength) {
            String guess = guesses[next];
            next++;
            return guess;
        }
    }

    private static class SilentView implements GameView {
        private List<String> errors = new ArrayList<String>();
        private GameStatus finalStatus;

        public void displayBoard(List<GuessResult> attempts, int remainingAttempts) {
        }

        public void displayError(String message) {
            errors.add(message);
        }

        public void displayGameResult(GameStatus status, String secretWord) {
            finalStatus = status;
        }
    }

    @Test
    public void invalidGuessesDoNotSpendAttempts() {
        GameRules rules = new StandardWordleRules();
        GameBoard board = new DefaultGameBoard(rules);
        SilentView view = new SilentView();
        // Коротке слово, слово не зі словника, правильна відповідь
        String[] guesses = {"cat", "zzzzz", "APPLE"};

        GameController controller = new GameController(new FakeDictionary(), new FixedLimit(),
                rules, board, new ScriptedPlayer(guesses), view);
        controller.run();

        assertEquals(2, view.errors.size());
        assertEquals(1, board.getAttempts().size());
        assertEquals(GameStatus.WON, view.finalStatus);
    }

    @Test
    public void aiPlayerFindsWordUsingHistory() {
        GameRules rules = new StandardWordleRules();
        GameBoard board = new DefaultGameBoard(rules);
        SilentView view = new SilentView();
        WordDictionary dictionary = new FakeDictionary();

        GameController controller = new GameController(dictionary, new FixedLimit(),
                rules, board, new SimpleAiPlayer(dictionary, rules), view);
        controller.run();

        assertEquals(GameStatus.WON, view.finalStatus);
        assertEquals(0, view.errors.size());
    }
}
