package controller;
import util.Metrics;
import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulation {
    private TrafficStrategy currentStrategy = new FixedCycleStrategy();
    private List<Vehicle> vehicles = new ArrayList<>();
    private TrafficLight trafficLight = new TrafficLight();
    private Random random = new Random();
    private double spawnTimer = 0;
    private Intersection intersectionData;

    public Simulation() {
        intersectionData = new Intersection() {
            @Override
            public int getQueueLength() {
                return (int) vehicles.stream().filter(v -> Math.abs(v.getSpeed()) < 0.1).count();
            }
        };
    }

    public Intersection getIntersectionData() {
        return intersectionData;
    }

    public void setTrafficStrategy(TrafficStrategy strategy) {
        this.currentStrategy = strategy;
        System.out.println("Estratégia alterada para: " + strategy.getClass().getSimpleName());
    }

    public void reset() {
        vehicles.clear();
        spawnTimer = 0;
        trafficLight = new TrafficLight();
    }

    public void tick(double deltaTime) {
        trafficLight.update(deltaTime, currentStrategy, intersectionData);

        boolean policiaPresente = vehicles.stream().anyMatch(v -> v.isEmergency());
        spawnTimer += deltaTime;
        if (spawnTimer >= 1.5) {
            spawnVehicle();
            spawnTimer = 0;
        }

        TrafficLight.Color color = trafficLight.getColor();
        boolean hStop = (color == TrafficLight.Color.RED || color == TrafficLight.Color.YELLOW);
        boolean vStop = (color == TrafficLight.Color.GREEN || color == TrafficLight.Color.YELLOW);

        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            boolean devePararPelaPolicia = !v.isEmergency() && policiaPresente;
            boolean sinalParagem;
            if (v.getDirection() == Vehicle.Direction.HORIZONTAL) {
                sinalParagem = hStop || devePararPelaPolicia;
            } else {
                sinalParagem = vStop || devePararPelaPolicia;
            }
            if (v.isEmergency()) {
                v.update(deltaTime, false, vehicles);
            } else {
                v.update(deltaTime, sinalParagem, vehicles);
            }
            if (v.getPosition() > 900 || v.getPosition() < -100) {
                Metrics.addCarServed();
                vehicles.remove(i--);
            }
        }
    }

    private void spawnVehicle() {
        Vehicle.Direction dir = random.nextBoolean() ? Vehicle.Direction.HORIZONTAL : Vehicle.Direction.VERTICAL;
        double baseSpeed = (100 + random.nextDouble() * 50);
        double directionFactor = (random.nextBoolean() ? 1 : -1);
        double speed = baseSpeed * directionFactor;
        Vehicle v = new Vehicle(speed, dir);
        if (random.nextDouble() < 0.07) {
            v.setEmergency(true);
            v.setSpeed(speed * 1.5);
        }
        v.setPosition(v.getSpeed() > 0 ? -60 : 860);
        boolean clear = vehicles.stream().noneMatch(other ->
                other.getDirection() == dir && Math.abs(other.getPosition() - v.getPosition()) < 80);
        if (clear) vehicles.add(v);
    }

    public List<Vehicle> getVehicles() { return vehicles; }
    public TrafficLight getTrafficLight() { return trafficLight; }




    public int getQueueLengthHorizontalPositive() {
        return (int) vehicles.stream()
                .filter(v -> v.getDirection() == Vehicle.Direction.HORIZONTAL && v.getInitialSpeed() > 0 && v.isWaiting())
                .count();
    }

    public int getQueueLengthHorizontalNegative() {
        return (int) vehicles.stream()
                .filter(v -> v.getDirection() == Vehicle.Direction.HORIZONTAL && v.getInitialSpeed() < 0 && v.isWaiting())
                .count();
    }

    public int getQueueLengthVerticalPositive() {
        return (int) vehicles.stream()
                .filter(v -> v.getDirection() == Vehicle.Direction.VERTICAL && v.getInitialSpeed() > 0 && v.isWaiting())
                .count();
    }

    public int getQueueLengthVerticalNegative() {
        return (int) vehicles.stream()
                .filter(v -> v.getDirection() == Vehicle.Direction.VERTICAL && v.getInitialSpeed() < 0 && v.isWaiting())
                .count();
    }



}

