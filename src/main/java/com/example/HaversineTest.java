package com.example;

import java.nio.file.Paths;
import org.apache.lucene.util.SloppyMath;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class HaversineTest {

    public static void main(String[] args) {

        // 1. Read input coordinates from JSON
        ObjectMapper mapper = new ObjectMapper();
        HaversineInput input = null;
        try {
            File inputFile = new File("haversine_input.json");
            input = mapper.readValue(inputFile, HaversineInput.class);
        } catch (Exception e) {
            System.err.println("Error reading input JSON:");
            e.printStackTrace();
            return;
        }

        double lat1 = input.lat1;
        double lon1 = input.lon1;
        double lat2 = input.lat2;
        double lon2 = input.lon2;

        // Call the method directly
        double distanceMeters = SloppyMath.haversinMeters(lat1, lon1, lat2, lon2);

        // 2. Create the result object
        String start = String.format("%.4f, %.4f", lat1, lon1);
        String end = String.format("%.4f, %.4f", lat2, lon2);
        HaversineResult result = new HaversineResult(start, end, distanceMeters);

        // 3. Serialize and write to disk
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
