package com.cars.knowledge;

import com.cars.model.Algorithm;
import java.util.ArrayList;
import java.util.List;

public class AlgorithmRepository {

    public List<Algorithm> getAlgorithms() {

        List<Algorithm> algorithms = new ArrayList<>();

        // Sorting
        algorithms.add(new Algorithm("Merge Sort", "SORTING", "O(N log N)"));
        algorithms.add(new Algorithm("Quick Sort", "SORTING", "O(N log N)"));

        // Searching
        algorithms.add(new Algorithm("Binary Search", "SEARCHING", "O(log N)"));
        algorithms.add(new Algorithm("Linear Search", "SEARCHING", "O(N)"));

        // Graph Algorithms
        algorithms.add(new Algorithm("BFS", "GRAPH", "O(V + E)"));
        algorithms.add(new Algorithm("DFS", "GRAPH", "O(V + E)"));
        algorithms.add(new Algorithm("Dijkstra", "GRAPH", "O(E log V)"));
        algorithms.add(new Algorithm("Bellman-Ford", "GRAPH", "O(VE)"));

        // Range Query
        algorithms.add(new Algorithm("Segment Tree", "RANGE_QUERY", "O(N log N)"));
        algorithms.add(new Algorithm("Sparse Table", "RANGE_QUERY", "O(1)"));

        return algorithms;
    }
}