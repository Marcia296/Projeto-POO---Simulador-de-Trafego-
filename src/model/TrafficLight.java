package model;

import model.state.LightState;
import model.state.RedState;
import controller.TrafficStrategy;

public class TrafficLight {
    public enum Color { GREEN, YELLOW, RED }
    private LightState currentState = new RedState();

    public void update(double deltaTime, TrafficStrategy strategy, Intersection intersection) {

        currentState.update(this, deltaTime, strategy, intersection);
    }

    public void setState(LightState newState) {
        this.currentState = newState;
    }

    public Color getColor() {
        return currentState.getColorName();
    }
}
