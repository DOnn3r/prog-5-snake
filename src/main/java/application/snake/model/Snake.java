package application.snake.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Snake {
    private final LinkedList<Position> body = new LinkedList<>();
    private Direction direction = Direction.RIGHT;

    public Snake(){
        body.add(new Position(10, 10));
        body.add(new Position(10, 9));
        body.add(new Position(10, 8));
    }

    public void changeDirection(Direction newDir) throws IOException {
        if (System.in.available() > 0) {
            char character = (char) System.in.read();
            if (character == 'a' && !direction.equals(Direction.RIGHT)) direction = Direction.LEFT;
            else if (character == 'd' && !direction.equals(Direction.LEFT)) direction = Direction.RIGHT;
            else if (character == 'w' && !direction.equals(Direction.DOWN)) direction = Direction.UP;
            else if (character == 's' && !direction.equals(Direction.UP)) direction = Direction.DOWN;
        }
    }

    public List<Position> getBody() {
        return body;
    }

    public Position getHead() {
        return body.getFirst();
    }

    public Position nextHead() {
        return getHead().movement(direction);
    }

    public void move(boolean grow) {
        body.addFirst(nextHead());
        if (!grow) body.removeLast();
    }

    public boolean contains(Position pos) {
        return body.contains(pos);
    }
}
