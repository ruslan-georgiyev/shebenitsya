package game;

import game.interfaces.AttemptLimit;
import game.interfaces.GameBoard;
import game.interfaces.GameRules;
import game.interfaces.GameView;
import game.interfaces.Player;
import game.interfaces.WordDictionary;
import game.model.GameStatus;
import game.model.GuessResult;

public class GameController {
    private WordDictionary dictionary;
    private AttemptLimit attemptLimit;
    private GameRules rules;
    private GameBoard board;
    private Player player;
    private GameView view;

    public GameController(WordDictionary dictionary, AttemptLimit attemptLimit, GameRules rules,
                          GameBoard board, Player player, GameView view) {
        this.dictionary = dictionary;
        this.attemptLimit = attemptLimit;
        this.rules = rules;
        this.board = board;
        this.player = player;
        this.view = view;
    }

    public void run() {
        String secretWord = dictionary.getRandomWord();
        if (secretWord == null) {
            view.displayError("Словник порожній або не знайдений");
            return;
        }

        board.initialize(secretWord, attemptLimit.getMaxAttempts());
        view.displayBoard(board.getAttempts(), board.getRemainingAttempts());

        while (board.getStatus() == GameStatus.IN_PROGRESS) {
            String guess = player.makeGuess(board.getAttempts(), secretWord.length());
            if (guess == null) {
                view.displayError("Гру перервано");
                return;
            }
            guess = guess.trim().toLowerCase();

            if (!rules.isValidLength(guess, secretWord)) {
                view.displayError("Слово повинно мати літер: " + secretWord.length());
            } else if (!dictionary.contains(guess)) {
                view.displayError("Такого слова немає у словнику");
            } else {
                GuessResult result = rules.evaluateGuess(secretWord, guess);
                board.addAttempt(result);
                view.displayBoard(board.getAttempts(), board.getRemainingAttempts());
            }
        }

        view.displayGameResult(board.getStatus(), secretWord);
    }
}
