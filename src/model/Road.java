package model;

import java.util.ArrayList;
import java.util.List;

public class Road {
    private double length;


    private List<Vehicle> vehicles = new ArrayList<>();

    public Road(double length) {
        this.length = length;
    }
    public double getLength() {return length;}
    }

