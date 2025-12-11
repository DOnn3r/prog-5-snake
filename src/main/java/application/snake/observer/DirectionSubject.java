package application.snake.observer;

import application.snake.model.Direction;

import java.util.ArrayList;
import java.util.List;

public class DirectionSubject {
    private final List<DirectionObserver> observers = new ArrayList<>();

    public void addObserver(DirectionObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(Direction direction) {
        for (DirectionObserver observer : observers) {
            observer.onDirectionChanged(direction);
        }
    }
}
