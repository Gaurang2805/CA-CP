package com.cars.presentation;

import com.cars.model.Algorithm;
import com.cars.model.ProblemModel;
import com.cars.processing.InputParser;
import com.cars.decision.RecommendationEngine;
import com.cars.decision.ReasonGenerator;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RecommendationController {

    @PostMapping("/recommend")
    public Map<String, String> recommend(@RequestBody Map<String, String> request) {

        String problemText = request.get("problemText");

        // Step 1: Parse input
        InputParser parser = new InputParser();
        ProblemModel model = parser.parse(problemText);

        // Step 2: Recommend algorithm
        RecommendationEngine engine = new RecommendationEngine();
        Algorithm algo = engine.recommend(model);

        // Step 3: Generate reason
        ReasonGenerator reasonGenerator = new ReasonGenerator();
        String reason = reasonGenerator.generateReason(algo, model);

        // Step 4: Prepare response
        Map<String, String> response = new HashMap<>();
        response.put("algorithm", algo.getName());
        response.put("complexity", algo.getTimeComplexity());
        response.put("reason", reason);

        return response;
    }
}