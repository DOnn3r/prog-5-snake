package application.snake.observer;

import application.snake.model.Direction;

public interface DirectionObserver {
    void onDirectionChanged(Direction direction);
}
