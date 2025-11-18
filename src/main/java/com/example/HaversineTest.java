package com.example;

import org.apache.lucene.util.SloppyMath;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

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

        // 2. Create the result object
        String start = String.format("%.4f, %.4f", lat1, lon1);
        String end = String.format("%.4f, %.4f", lat2, lon2);
        HaversineResult result = new HaversineResult(start, end, distanceMeters);

        // 3. Serialize and write to disk
        ObjectMapper mapper = new ObjectMapper();
        
        // Define the output file name
        File outputFile = new File("haversine_test_result.json");
        
        try {
            // This single line serializes the object and writes it to the file.
            mapper.writerWithDefaultPrettyPrinter().writeValue(outputFile, result);
            
            System.out.println("Serialization complete!");
            System.out.println("File saved to disk at: " + outputFile.getAbsolutePath());
            
        } catch (Exception e) {
            System.err.println("Error writing JSON to file:");
            e.printStackTrace();
        }
    }
}
