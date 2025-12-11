package application.snake.model;

import java.util.Random;

public class Food {
    private Position position;
    private final Random random = new Random();

    public Food(int height, int width) {
        generate(height, width);
    }

    public void generate(int height, int width) {
        position = new Position(
                random.nextInt(height - 2) + 1,
                random.nextInt(width - 2) + 1
        );
    }

    public Position getPosition() {
        return position;
    }
}
