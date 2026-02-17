package mediator;

import game.Cell;

import java.awt.*;
import java.util.ArrayList;

public interface User {
    void sendMessage(Event event, ArrayList<Cell> squares, String msg);
    void recieveMessage(Event event, ArrayList<Cell> squares,String msg);


}
