package mediator;

import game.Cell;

import java.awt.*;
import java.util.ArrayList;

public class Mediator implements MediatorInterface{

    private ArrayList<User> users = new ArrayList<>();


    @Override
    public void addUser(User user) {
        users.add(user);
    }




    @Override
    public void sendMessage(User sender, Event event, ArrayList<Cell> squares, String msg) {

        System.out.println("mediator: "+ sender.getClass()
                +" event:"+event
                +" sq:"+squares
                +"msg:"+msg);

//        for (User user: users){
//            if (user!=sender){
//                user.recieveMessage(event,squares,msg);
//            }
//        }


    }
}
