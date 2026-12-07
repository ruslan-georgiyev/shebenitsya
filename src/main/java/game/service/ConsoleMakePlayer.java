package game.service;
import game.interfaces.GameRules;
import game.interfaces.Player;
import game.interfaces.MakePlayer;
import game.interfaces.WordDictionary;
import java.util.Scanner;

public class ConsoleMakePlayer implements MakePlayer {
    private Scanner scanner;
    private WordDictionary dictionary;
    private GameRules rules;

    public ConsoleMakePlayer(Scanner scanner,WordDictionary dictionary, GameRules rules){
        this.scanner=scanner;
        this.dictionary=dictionary;
        this.rules=rules;

    }
    @Override
    public Player createPlayer(){
        System.out.println("Хто грає? 1 - людина, 2 - комп'ютер");
        String choice = "1";
        if(scanner.hasNextLine()){
            choice = scanner.nextLine().trim();
        }

        Player player;
        if (choice.equals("2")) {
            return new SimpleAiPlayer(dictionary, rules);
        } else {
            return new ConsoleHumanPlayer(scanner);
        }
    }
}
