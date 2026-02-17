package mediator;

import game.Cell;

import java.util.ArrayList;

public class NullMediator implements MediatorInterface{
    @Override
    public void addUser(User user) {

    }

    @Override
    public void sendMessage(User sender, Event event, ArrayList<Cell> squares, String msg) {

    }
}
