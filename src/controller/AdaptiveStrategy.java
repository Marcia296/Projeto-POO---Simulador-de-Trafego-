package controller;

import model.TrafficLight;
import model.Intersection;

public class AdaptiveStrategy implements TrafficStrategy {
    @Override
    public double getNextDuration(TrafficLight light, Intersection intersection) {
        int queue = intersection.getQueueLength();
        if (queue < 3) {
            return 5;
        } else if (queue == 4) {
            return 6;

        } else {return 10;}


    }
}
