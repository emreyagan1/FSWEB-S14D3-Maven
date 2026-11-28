package org.example.arge;

public class CarSkeleton {

    private String name;
    private String description;

    public CarSkeleton() {
    }

    public CarSkeleton(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String startEngine() {
        return "CarSkeleton: startEngine() called";
    }

    public String drive() {
        return runEngine();
    }

    protected String runEngine() {
        return "CarSkeleton: runEngine() called";
    }
}