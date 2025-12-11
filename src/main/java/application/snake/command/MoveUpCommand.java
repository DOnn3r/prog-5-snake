package application.snake.command;

import application.snake.model.Direction;
import application.snake.observer.DirectionSubject;

public class MoveUpCommand implements Command {
    private final DirectionSubject subject;

    public MoveUpCommand(DirectionSubject subject) {
        this.subject = subject;
    }

    public void execute() {
        subject.notifyObservers(Direction.UP);
    }
}
