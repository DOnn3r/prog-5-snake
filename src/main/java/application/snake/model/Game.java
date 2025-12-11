package application.snake.model;

import application.snake.factory.GameFactory;
import application.snake.observer.DirectionObserver;
import application.snake.state.GameOverState;
import application.snake.state.GameState;
import application.snake.state.PlayingState;

public class Game {
    public static final int SCREEN_HEIGHT = 20;
    public static final int SCREEN_WIDTH = 40;
    public static final int TICK = 120;

    private final Snake snake;
    private final Food food;
    private GameState state;
    private int score = 0;

    public Game() {
        GameFactory factory = new GameFactory();
        snake = factory.createSnake();
        food = factory.createFood(SCREEN_HEIGHT, SCREEN_WIDTH);
        state = new PlayingState();
    }

    public int getScore() { return score; }

    public void setState(GameState newState) {
        this.state = newState;
    }

    public DirectionObserver getSnake() { return (DirectionObserver) snake; }
    public Food getFood() { return food; }

    public void render() {
        state.render(this);
    }

    public void updateLogic() {
        Position next = snake.nextHead();

        // Collision walls or self
        if (next.x <= 0 || next.x >= SCREEN_HEIGHT - 1 ||
                next.y <= 0 || next.y >= SCREEN_WIDTH - 1 ||
                snake.contains(next)) {
            setState(new GameOverState());
            return;
        }

        boolean eat = next.equals(food.getPosition());
        snake.move(eat);

        if (eat) {
            score++;
            food.generate(SCREEN_HEIGHT, SCREEN_WIDTH);
        }
    }

    public void renderLogic() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < SCREEN_HEIGHT; i++) {
            for (int j = 0; j < SCREEN_WIDTH; j++) {

                Position p = new Position(i, j);

                if (p.equals(food.getPosition())) sb.append("*");
                else if (snake.contains(p)) sb.append("#");
                else if (i == 0 || j == 0 || i == SCREEN_HEIGHT - 1 || j == SCREEN_WIDTH - 1)
                    sb.append("X");
                else sb.append(" ");
            }
            sb.append("\n");
        }

        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println(sb);
        System.out.println("Score : " + score);
    }
}
