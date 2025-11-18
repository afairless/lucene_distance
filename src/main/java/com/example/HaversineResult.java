package com.example;

public class HaversineResult {
    private String startPoint;
    private String endPoint;
    private double distanceMeters;

    // Constructor
    public HaversineResult(String startPoint, String endPoint, double distanceMeters) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.distanceMeters = distanceMeters;
    }

    // Getters (Required by Jackson for serialization)
    public String getStartPoint() {
        return startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public double getDistanceMeters() {
        return distanceMeters;
    }
    
    // Setters are not strictly needed for this example, but often included
}
