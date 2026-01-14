package model;

import java.util.ArrayList;
import java.util.List;

public class Intersection {

    private List<Vehicle> waitingQueue = new ArrayList<>();

    public int getQueueLength() {
        return waitingQueue.size();
    }

    public void addVehicleToQueue(Vehicle v) {
        waitingQueue.add(v);
    }

    public void clearQueue() {
        waitingQueue.clear();
    }
}