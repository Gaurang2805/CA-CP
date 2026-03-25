package com.cars.decision;

import com.cars.model.Algorithm;
import com.cars.model.ProblemModel;
import com.cars.knowledge.AlgorithmRepository;

import java.util.List;

public class RecommendationEngine {

    public Algorithm recommend(ProblemModel model) {

        AlgorithmRepository repository = new AlgorithmRepository();
        List<Algorithm> algorithms = repository.getAlgorithms();

        ComplexityAnalyzer analyzer = new ComplexityAnalyzer();

        for (Algorithm algorithm : algorithms) {

            // Step 1: Match problem type
            if (!algorithm.getCategory().equalsIgnoreCase(model.getProblemType())) {
                continue;
            }

            // Step 2: Check feasibility
            boolean feasible = analyzer.isFeasible(algorithm.getTimeComplexity(), model);

            if (feasible) {
                return algorithm; // return first feasible
            }
        }

        return null;
    }
}