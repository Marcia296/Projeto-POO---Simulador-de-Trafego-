package model;

import util.Metrics;
import java.util.List;

public class Vehicle {
    public enum Direction { HORIZONTAL, VERTICAL }

    private double position;
    private double speed;
    private Direction direction;
    private boolean isWaiting = false;
    private double waitStartTime;
    private boolean isEmergency = false;
    private double initialSpeed;

    public Vehicle(double speed, Direction dir) {
        this.speed = speed;
        this.direction = dir;
        this.initialSpeed = speed;
    }
    public double getInitialSpeed() {
        return initialSpeed;
    }

    public boolean isWaiting() {
        return isWaiting;
    }

    public void update(double deltaTime, boolean lightIsRed, List<Vehicle> allVehicles) {

        double intersectionStart = 300.0;
        double intersectionEnd = 500.0;
        double stopLine = (speed > 0) ? 275.0 : 525.0;


        boolean policeComing = allVehicles.stream().anyMatch(other ->
                other.isEmergency() && other.direction == this.direction &&
                        (this.speed > 0 ? other.position < this.position : other.position > this.position)
        );


        for (Vehicle other : allVehicles) {
            if (other == this) continue;


            if (other.direction == this.direction && Math.signum(other.speed) == Math.signum(this.speed)) {
                double distance = (speed > 0) ? (other.position - this.position) : (this.position - other.position);
                if (!this.isEmergency && distance > 0 && distance < 75.0) return;
            }


            if (!this.isEmergency && other.direction != this.direction) {

                boolean nearEntrance = (speed > 0) ? (position < intersectionStart && position > intersectionStart - 50)
                        : (position > intersectionEnd && position < intersectionEnd + 50);

                if (nearEntrance) {

                    if (other.position > intersectionStart - 20 && other.position < intersectionEnd + 20) {
                        return;
                    }
                }
            }
        }


        boolean shouldStop = false;
        if (!this.isEmergency) {
            if (policeComing) {
                shouldStop = true;
            } else if (lightIsRed) {

                if (speed > 0 && position < stopLine && position > stopLine - 60) shouldStop = true;
                else if (speed < 0 && position > stopLine && position < stopLine + 60) shouldStop = true;
            }
        }

        if (shouldStop) {
            if (!isWaiting) {
                isWaiting = true;
                waitStartTime = System.currentTimeMillis();
            }
            return;
        }

        if (isWaiting) {
            Metrics.addWaitTime((System.currentTimeMillis() - waitStartTime) / 1000.0);
            Metrics.addCarServed();
            isWaiting = false;
        }

        position += speed * deltaTime;
    }

    public void setEmergency(boolean isEmergency) { this.isEmergency = isEmergency; }
    public boolean isEmergency() { return isEmergency; }
    public double getPosition() { return position; }
    public Direction getDirection() { return direction; }
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
    public void setPosition(double pos) { this.position = pos; }
    public double getWaitTime() {
        return isWaiting ? (System.currentTimeMillis() - waitStartTime) / 1000.0 : 0;
    }
}