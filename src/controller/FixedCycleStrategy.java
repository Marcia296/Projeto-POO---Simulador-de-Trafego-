package controller;

import model.TrafficLight;
import model.Intersection;

public class FixedCycleStrategy implements TrafficStrategy {
    @Override
    public double getNextDuration(TrafficLight light, Intersection intersection) {
        return 5.0;
    }
}