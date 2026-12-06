package game.service;

import game.interfaces.Player;
import game.model.GuessResult;
import java.util.List;
import java.util.Scanner;

public class ConsoleHumanPlayer implements Player {
    private Scanner scanner;

    public ConsoleHumanPlayer(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String makeGuess(List<GuessResult> history, int wordLength) {
        System.out.print("Введіть англійське слово (літер: " + wordLength + "): ");
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }
}
