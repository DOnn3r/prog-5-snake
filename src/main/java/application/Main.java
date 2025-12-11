package application;

import application.snake.command.*;
import application.snake.model.Game;
import application.snake.observer.DirectionSubject;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException, IOException {
        Game game = new Game();
        DirectionSubject subject = new DirectionSubject();
        subject.addObserver(game.getSnake());

        Command up = new MoveUpCommand(subject);
        Command down = new MoveDownCommand(subject);
        Command left = new MoveLeftCommand(subject);
        Command right = new MoveRightCommand(subject);

        while (true) {

            if (System.in.available() > 0) {
                char c = (char) System.in.read();

                switch (c) {
                    case 'w': up.execute(); break;
                    case 's': down.execute(); break;
                    case 'a': left.execute(); break;
                    case 'd': right.execute(); break;
                }
            }

            game.render();

            Thread.sleep(Game.TICK);
        }
    }
}