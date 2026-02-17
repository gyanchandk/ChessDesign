package mediator;

import game.Cell;

import java.awt.*;
import java.util.ArrayList;

public interface MediatorInterface {
    void addUser(User user);
    void sendMessage(User sender,Event event, ArrayList<Cell> squares,String msg);

}
