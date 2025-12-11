package application.snake.state;

import application.snake.model.Game;

public class PlayingState implements GameState {
    @Override
    public void render(Game game) {
        game.renderLogic();
    }
}