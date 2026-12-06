package game.service;

import game.interfaces.AttemptLimit;
import java.util.Random;

public class RandomAttemptLimit implements AttemptLimit {
    private Random random = new Random();

    @Override
    public int getMaxAttempts() {

        return random.nextInt(5) + 3;
    }
}
