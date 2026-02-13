package clock;

import game.Cell;
import mediator.Event;
import mediator.MediatorInterface;
import mediator.User;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class ClockTask extends TimerTask implements User  {
    private Timer timer;
    private long whiteTime,blackTime;
    private boolean white = true;
    long decrement =1000;
    boolean flag=true;
    private MediatorInterface mediator;

   ClockTask(Timer timer, long whiteTime, long blackTime, MediatorInterface mediator){
       this.timer = timer;
       this.whiteTime = whiteTime;
       this.blackTime = blackTime;
       this.mediator = mediator;

       mediator.addUser(this);
   }

   private void adjustDecrement(){

   }
    @Override
    public void run() {

       if (flag){
           adjustDecrement();
           flag = false;
       }

        if (white){
            whiteTime-=decrement;
        }else{
            blackTime-=decrement;
        }

        boolean gamerOver= false;
        String endMsg="";
        if(whiteTime<0){
            gamerOver=true;
            endMsg = "Black won by timout";
        }else if (blackTime<0){
            gamerOver=true;
            endMsg = "White won by timeout";
        }

        if (gamerOver){

            sendMessage(Event.GAME_OVER,null,endMsg);
            timer.cancel();
            return;
        }

        String msg;
        //msg = convertToDisplayFormat();

        msg = "time,"+whiteTime+","+blackTime;
        sendMessage(Event.SET_TIME,null,msg);
        //System.out.println(whiteTime+" "+blackTime);
    }

    private String convertToDisplayFormat(){
       return "time,"+convert(whiteTime)+","+convert(blackTime);
    }

    public String convert(long milliseconds){
       long minutes = (milliseconds/1000)/60;
       long seconds =(milliseconds/1000)%60;
       long ms = milliseconds %1000;

       return String.format("%02d:%02d",minutes,seconds);
    }


    @Override
    public void sendMessage(Event event, ArrayList<Cell> squares, String msg) {
        mediator.sendMessage(this,event,squares,msg);
    }

    @Override
    public void recieveMessage(Event event, ArrayList<Cell> squares, String msg) {
        if (event == Event.CLOCK_TICKING_FOR_WHITE){
            white=true;
        }
        else if (event == Event.CLOCK_TICKING_FOR_BLACK){
            white=false;
        }
        else if (event == Event.GAME_OVER){
            System.out.println(" game over msg recieved!");
            timer.cancel();
        }
    }
}
