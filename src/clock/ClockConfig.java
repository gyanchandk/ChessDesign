package clock;

import mediator.MediatorInterface;

import java.util.Timer;

public class ClockConfig {

    public  ClockConfig(long whiteTime, long blackTime, MediatorInterface mediator){
        Timer timer = new Timer();

        ClockTask clockTask = new ClockTask(timer,whiteTime,blackTime,mediator);
        timer.scheduleAtFixedRate(clockTask,0,1000);

    }

    public static void main(String[] args) {

    }
}
