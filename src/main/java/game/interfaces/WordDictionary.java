package game.interfaces;

import java.util.List;

public interface WordDictionary {
    String getRandomWord();
    boolean contains(String word);
    List<String> getWords();
}
