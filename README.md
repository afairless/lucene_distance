# Haversine Distance Calculator

This project is a simple Java application that calculates the distance between pairs of geographic coordinates using the Haversine formula (via Apache Lucene's `SloppyMath.haversinMeters`). It reads input data from a JSON file, processes each coordinate pair, and writes the results to another JSON file.

## Features

- Reads coordinate pairs from a JSON file.
- Computes the great-circle (Haversine) distance between each pair.
- Outputs the results, including formatted start/end points and distances, to a JSON file.

## Purpose

The main goal of this project is to demonstrate how to:
- Read and parse JSON input in Java using Jackson.
- Compute the great-circle distance between two points on the Earth using the Haversine formula.
- Serialize results back to JSON.
- Use Maven for dependency management and building.

## Project Structure

```
.
├── pom.xml
├── haversine_input.json
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   ├── HaversineInput.java
│                   ├── HaversineResult.java
│                   └── HaversineTest.java
```

- **HaversineInput.java**: Represents a pair of latitude/longitude points.
- **HaversineResult.java**: Represents the result of a Haversine calculation (start/end points and distance).
- **HaversineTest.java**: Main class that reads input, computes distances, and writes output.
- **haversine_input.json**: Example input file with coordinate pairs.
- **pom.xml**: Maven build file with dependencies.

## Prerequisites

- Java 17 or higher
- Maven 3.x

## Usage

1. **Edit `haversine_input.json`**  
   Place your coordinate pairs in the following format. The file should be located in the project root directory:
   ```json
   [
     { "lat1": 40.7128, "lon1": -74.0060, "lat2": 51.5074, "lon2": 0.1278 },
     { "lat1": 34.0522, "lon1": -118.2437, "lat2": 48.8566, "lon2": 2.3522 }
   ]
   ```

2. **Build and Run the Project**
   ```
   mvn clean compile exec:java -Dexec.mainClass="com.example.HaversineTest"
   ```

3. **Check the Output**  
   After running, the results will be written to `haversine_test_result.json` in the project root directory. This file will be created when the program runs if it does not already exist. Example output:
   ```json
   [
     {
       "startPoint": "40.7128, -74.0060",
       "endPoint": "51.5074, 0.1278",
       "distanceMeters": 5587014.511679275
     },
     {
       "startPoint": "34.0522, -118.2437",
       "endPoint": "48.8566, 2.3522",
       "distanceMeters": 9085521.324560411
     }
   ]
   ```

## Dependencies

- [Apache Lucene Core](https://lucene.apache.org/core/) (for Haversine calculation)
- [Jackson Databind](https://github.com/FasterXML/jackson-databind) (for JSON parsing)

All dependencies are managed and automatically downloaded by Maven.

