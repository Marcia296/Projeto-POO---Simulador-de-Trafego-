package model.state;

import model.TrafficLight;
import model.Intersection;
import controller.TrafficStrategy;

public interface LightState {

    void update(TrafficLight context, double deltaTime, TrafficStrategy strategy, Intersection intersection);
    TrafficLight.Color getColorName();
}