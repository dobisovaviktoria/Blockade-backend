package be.kdg.Model;

public class Timer {

    public Timer(){}
    private double startTime;
    /**
     * Sets the start time to the current system time.
     *
     * @return the start time in milliseconds
     */
    public double start(){
        startTime = System.currentTimeMillis();
        return startTime;
    }

    /**
     * Captures the current time and calculates the elapsed time since the start time in seconds.
     *
     * @return the elapsed time in seconds
     */
    public double capture(){
        long captureTime = System.currentTimeMillis();
        return  (captureTime - this.startTime) / 1000 ;
    }
}
