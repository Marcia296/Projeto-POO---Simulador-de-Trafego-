package util;

public class SimulationTimer {

    private static long startTime = 0;
    private static long pausedTime = 0;
    private static boolean running = false;

    public static void start() {
        if (!running) {
            startTime = System.nanoTime() - pausedTime;
            running = true;
        }
    }

    public static void pause() {
        if (running) {
            pausedTime = System.nanoTime() - startTime;
            running = false;
        }
    }

    public static void reset() {
        startTime = 0;
        pausedTime = 0;
        running = false;
    }

    public static double getElapsedSeconds() {
        if (running) {
            return (System.nanoTime() - startTime) / 1_000_000_000.0;
        } else {
            return pausedTime / 1_000_000_000.0;
        }
    }
}
