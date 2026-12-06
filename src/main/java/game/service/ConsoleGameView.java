package game.service;

import game.interfaces.GameView;
import game.model.GameStatus;
import game.model.GuessResult;
import game.model.LetterStatus;
import java.util.List;

public class ConsoleGameView implements GameView {

    @Override
    public void displayBoard(List<GuessResult> attempts, int remainingAttempts) {
        System.out.println();
        if (attempts.isEmpty()) {
            System.out.println("Позначки: [A] - точно, (A) - є в іншому місці, A - не вгадано");
        }
        for (GuessResult result : attempts) {
            String line = "";
            for (int i = 0; i < result.getWord().length(); i++) {
                char letter = Character.toUpperCase(result.getWord().charAt(i));
                LetterStatus status = result.getStatuses().get(i);
                if (status == LetterStatus.EXACT) {
                    line = line + "[" + letter + "]";
                } else if (status == LetterStatus.PARTIAL) {
                    line = line + "(" + letter + ")";
                } else {
                    line = line + " " + letter + " ";
                }
            }
            System.out.println(line);
        }
        System.out.println("Залишилося спроб: " + remainingAttempts);
    }

    @Override
    public void displayError(String message) {
        System.out.println("Помилка: " + message);
    }

    @Override
    public void displayGameResult(GameStatus status, String secretWord) {
        if (status == GameStatus.WON) {
            System.out.println("Перемога! Слово: " + secretWord);
        } else if (status == GameStatus.LOST) {
            System.out.println("Поразка. Загадане слово: " + secretWord);
        }
    }
}
