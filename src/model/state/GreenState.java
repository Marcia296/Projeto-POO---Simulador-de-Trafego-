package model.state;

import model.TrafficLight;
import model.Intersection;
import controller.TrafficStrategy;

public class GreenState implements LightState {
    private double timer = 0;

    @Override
    public void update(TrafficLight context, double deltaTime, TrafficStrategy strategy, Intersection intersection) {
        timer += deltaTime;


        double duration = strategy.getNextDuration(context, intersection);

        if (timer >= duration) {
            context.setState(new YellowState());
        }
    }

    @Override
    public TrafficLight.Color getColorName() {
        return TrafficLight.Color.GREEN;
    }
}