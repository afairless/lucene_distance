 package com.example;

import org.apache.lucene.util.SloppyMath;

public class HaversineTest {

    public static void main(String[] args) {
        // Example: New York City to London
        // Coordinates:
        // NYC: 40.7128° N, -74.0060° W
        // London: 51.5074° N, 0.1278° W
        
        // Lucene's method signature:
        // haversinMeters(double lat1, double lon1, double lat2, double lon2)

        double lat1 = 40.7128;
        double lon1 = -74.0060;
        double lat2 = 51.5074;
        double lon2 = 0.1278;

        // Call the method directly
        double distanceMeters = SloppyMath.haversinMeters(lat1, lon1, lat2, lon2);

        // Convert to kilometers for readability (1 km = 1000 meters)
        double distanceKilometers = distanceMeters / 1000.0;
        
        System.out.println("--- Lucene SloppyMath.haversinMeters Test ---");
        System.out.println("Start Point (NYC): " + lat1 + ", " + lon1);
        System.out.println("End Point (London): " + lat2 + ", " + lon2);
        System.out.println("---------------------------------------------");
        System.out.printf("Calculated Distance: %,.2f meters%n", distanceMeters);
        System.out.printf("Calculated Distance: %,.2f kilometers%n", distanceKilometers);
    }
}
