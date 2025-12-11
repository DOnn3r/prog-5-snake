package application.snake.state;

import application.snake.model.Game;

public class GameOverState implements GameState{
    @Override
    public void render(Game game) {
        System.out.println("GAME OVER — Score = " + game.getScore());
    }
}
