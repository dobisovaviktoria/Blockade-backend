package be.kdg.Model;

public class Timer {

    public Timer(){}
    private double startTime;
    public double start(){
        startTime = System.currentTimeMillis();
        return startTime;
    }

    public double capture(){
        long captureTime = System.currentTimeMillis();
        return  (captureTime - this.startTime) / 1000 ;
    }
}
