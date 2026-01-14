package util;

public class Metrics {
    private static int carsServed = 0;
    private static double totalWaitTime = 0;

    public static synchronized void addCarServed() {
        carsServed++;
    }

    public static synchronized void addWaitTime(double seconds) {
        totalWaitTime += seconds;
    }


    public static double getAverageWaitTime() {
        return carsServed == 0 ? 0 : totalWaitTime / carsServed;
    }


    public static int getCarsServed() {
        return carsServed;
    }

    public static void reset() {
        carsServed = 0;
        totalWaitTime = 0;
    }
}