package com.cars.decision;

import com.cars.model.ProblemModel;

public class ComplexityAnalyzer {

    private static final long MAX_OPERATIONS = 100_000_000; // 10^8

    public boolean isFeasible(String complexity, ProblemModel model) {

        Long n = model.getConstraint("N");

        if (n == null) {
            return true; // If no constraint found, assume feasible for now
        }

        long estimatedOperations = estimateOperations(complexity, n);

        return estimatedOperations <= MAX_OPERATIONS;
    }

    private long estimateOperations(String complexity, long n) {

        switch (complexity) {

            case "O(N)":
                return n;

            case "O(log N)":
                return (long) (Math.log(n) / Math.log(2));

            case "O(N log N)":
                return (long) (n * (Math.log(n) / Math.log(2)));

            case "O(N^2)":
                return n * n;

            default:
                return Long.MAX_VALUE; // Unknown complexity treated as very large
        }
    }
}