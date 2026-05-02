package com.cars.presentation;

import com.cars.decision.ReasonGenerator;
import com.cars.model.ProblemModel;
import com.cars.model.Algorithm;
import com.cars.decision.RecommendationEngine;
import com.cars.processing.InputParser;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Constraint-Driven Algorithm Recommendation System ===");
        System.out.println("Enter full problem statement (type END on a new line to finish):");

        StringBuilder inputBuilder = new StringBuilder();
        String line;

        while (!(line = scanner.nextLine()).equalsIgnoreCase("END")) {
            inputBuilder.append(line).append("\n");
        }

        String fullInput = inputBuilder.toString();

        // Parse input
        InputParser parser = new InputParser();
        ProblemModel model = parser.parse(fullInput);

        // Display detected information
        System.out.println("\nDetected Problem Type: " + model.getProblemType());
        System.out.println("Detected Constraints: " + model.getAllConstraints());

        // Recommendation
        RecommendationEngine engine = new RecommendationEngine();
        Algorithm recommended = engine.recommend(model);

        if (recommended != null) {

        System.out.println("\nRecommended Algorithm: " + recommended.getName());
        System.out.println("Time Complexity: " + recommended.getTimeComplexity());

        // Generate reasoning
        ReasonGenerator reasonGenerator = new ReasonGenerator();
        String reason = reasonGenerator.generateReason(recommended, model);

        System.out.println("\n--- Reasoning ---");
        System.out.println(reason);

        } else {
            System.out.println("\nNo suitable algorithm found.");
        }
        scanner.close(); // Step 15.1
    }  
}