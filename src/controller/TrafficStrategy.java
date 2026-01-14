package controller;

import model.TrafficLight;
import model.Intersection;

public interface TrafficStrategy {

    double getNextDuration(TrafficLight light, Intersection intersection);
}