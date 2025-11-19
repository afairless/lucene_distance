package com.example;

import java.io.File;
import java.util.List;
import java.util.ArrayList;
import org.apache.lucene.util.SloppyMath;
import com.fasterxml.jackson.databind.ObjectMapper;

public class HaversineTest {

    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        List<HaversineInput> inputs = null;
        try {
            File inputFile = new File("haversine_input.json");
            // Read as a list of HaversineInput
            inputs = mapper.readValue(inputFile,
                mapper.getTypeFactory().constructCollectionType(List.class, HaversineInput.class));
        } catch (Exception e) {
            System.err.println("Error reading input JSON:");
            e.printStackTrace();
            return;
        }

        List<HaversineResult> results = new ArrayList<>();
        for (HaversineInput input : inputs) {
            double lat1 = input.lat1;
            double lon1 = input.lon1;
            double lat2 = input.lat2;
            double lon2 = input.lon2;

            double distanceMeters = SloppyMath.haversinMeters(lat1, lon1, lat2, lon2);

            String start = String.format("%.4f, %.4f", lat1, lon1);
            String end = String.format("%.4f, %.4f", lat2, lon2);
            results.add(new HaversineResult(start, end, distanceMeters));
        }

        File outputFile = new File("haversine_test_result.json");
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(outputFile, results);

            System.out.println("Serialization complete!");
            System.out.println("File saved to disk at: " + outputFile.getAbsolutePath());

        } catch (Exception e) {
            System.err.println("Error writing JSON to file:");
            e.printStackTrace();
        }
    }
}
