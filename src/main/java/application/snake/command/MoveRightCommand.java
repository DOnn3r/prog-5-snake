package application.snake.command;

import application.snake.model.Direction;
import application.snake.observer.DirectionSubject;

public class MoveRightCommand implements Command {
    private final DirectionSubject subject;

    public MoveRightCommand(DirectionSubject direction) {
        this.subject = direction;
    }

    @Override
    public void execute() {
        subject.notifyObservers(Direction.RIGHT);
    }
}
