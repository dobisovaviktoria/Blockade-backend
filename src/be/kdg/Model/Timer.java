package be.kdg.Model;

public class Timer {

    public Timer(){}
    private long startTime;
    public long start(){
        startTime = System.currentTimeMillis();
        return startTime;
    }

    public long capture(){
        long captureTime = System.currentTimeMillis();
        return  (captureTime - this.startTime) / 1000 ;
    }
}
