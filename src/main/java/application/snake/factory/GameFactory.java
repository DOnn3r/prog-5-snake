package application.snake.factory;

import application.snake.model.Food;
import application.snake.model.Snake;

public class GameFactory {
    public Snake createSnake() {
        return new Snake();
    }

    public Food createFood(int h, int w) {
        return new Food(h, w);
    }
}
