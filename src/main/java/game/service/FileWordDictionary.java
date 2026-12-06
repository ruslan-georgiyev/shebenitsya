package game.service;

import game.interfaces.WordDictionary;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class FileWordDictionary implements WordDictionary {
    private List<String> words = new ArrayList<String>();
    private Random random = new Random();

    public FileWordDictionary(String fileName) {
        InputStream stream = FileWordDictionary.class.getResourceAsStream(fileName);
        if (stream == null) {
            return;
        }
        Scanner scanner = new Scanner(stream, "UTF-8");
        while (scanner.hasNextLine()) {
            String word = scanner.nextLine().trim().toLowerCase();
            if (!word.isEmpty()) {
                words.add(word);
            }
        }
        scanner.close();
    }

    @Override
    public String getRandomWord() {
        if (words.isEmpty()) {
            return null;
        }
        return words.get(random.nextInt(words.size()));
    }

    @Override
    public boolean contains(String word) {
        return words.contains(word.toLowerCase());
    }

    @Override
    public List<String> getWords() {
        return new ArrayList<String>(words);
    }
}
