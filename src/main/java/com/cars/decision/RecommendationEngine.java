package com.cars.decision;

import com.cars.model.Algorithm;
import com.cars.model.ProblemModel;
import com.cars.knowledge.AlgorithmRepository;

import java.util.ArrayList;
import java.util.List;

public class RecommendationEngine {

    public Algorithm recommend(ProblemModel model) {

    AlgorithmRepository repository = new AlgorithmRepository();
    List<Algorithm> algorithms = repository.getAlgorithms();

    ComplexityAnalyzer analyzer = new ComplexityAnalyzer();

    if (model.getProblemType().equalsIgnoreCase("SEARCHING")) {

    if (model.isSorted()) {
        // Sorted → Binary Search
        return new Algorithm("Binary Search", "SEARCHING", "O(log N)");
    } else {
        // Not sorted → Linear Search
        return new Algorithm("Linear Search", "SEARCHING", "O(N)");
    }
    }

    List<Algorithm> feasibleAlgorithms = new ArrayList<>();

    // SPECIAL RULE: Shortest Path Handling
    if (model.getProblemType().equalsIgnoreCase("GRAPH")) {

        // Check if shortest path problem
        // We detect using keyword (simple approach)
        // Later we can improve

        if (model.getAllConstraints().containsKey("V") &&
            model.getAllConstraints().containsKey("E")) {

            for (Algorithm algo : algorithms) {

                if (algo.getName().equals("Dijkstra")) {
                    return algo;
                }
            }
        }
    }

    // Normal flow
    for (Algorithm algorithm : algorithms) {

        if (!algorithm.getCategory().equalsIgnoreCase(model.getProblemType())) {
            continue;
        }

        if (analyzer.isFeasible(algorithm.getTimeComplexity(), model)) {
            feasibleAlgorithms.add(algorithm);
        }
    }

    Algorithm best = selectBest(feasibleAlgorithms);

    if (best != null) {
        return best;
    }

    // Fallback: return general-purpose algorithm
    return getDefaultAlgorithm(model);
    }

    private Algorithm getDefaultAlgorithm(ProblemModel model) {

    String type = model.getProblemType();

    if (type.equalsIgnoreCase("SORTING")) {
        return new Algorithm("Merge Sort", "SORTING", "O(N log N)");
    }

    if (type.equalsIgnoreCase("SEARCHING")) {
        return new Algorithm("Linear Search", "SEARCHING", "O(N)");
    }

    if (type.equalsIgnoreCase("GRAPH")) {
        return new Algorithm("BFS", "GRAPH", "O(V + E)");
    }

    return new Algorithm("Brute Force", "GENERAL", "O(N^2)");
    }

    private Algorithm selectBest(List<Algorithm> algorithms) {

        if (algorithms.isEmpty()) return null;

        Algorithm best = algorithms.get(0);

        for (Algorithm algo : algorithms) {

            if (getRank(algo.getTimeComplexity()) < getRank(best.getTimeComplexity())) {
                best = algo;
            }

            // Special preference: Merge Sort over Quick Sort
            if (algo.getName().equals("Merge Sort")) {
                best = algo;
            }
        }

        return best;
    }

    private int getRank(String complexity) {

        switch (complexity) {
            case "O(1)": return 1;
            case "O(log N)": return 2;
            case "O(N)": return 3;
            case "O(N log N)": return 4;
            case "O(N^2)": return 5;
            case "O(V + E)": return 3;
            case "O(E log V)": return 4;
            case "O(VE)": return 6;
            default: return 100;
        }
    }
}