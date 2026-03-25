package com.cars.processing;

import com.cars.model.ProblemModel;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    public ProblemModel parse(String inputText) {

        ProblemModel model = new ProblemModel();

        extractConstraints(inputText, model);
        detectProblemType(inputText, model);

        return model;
    }

    private void extractConstraints(String text, ProblemModel model) {

        // Pattern to detect things like: N <= 100000 or N ≤ 10^5
        Pattern pattern = Pattern.compile("([A-Za-z]+)\\s*(<=|≤)\\s*(\\d+)");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String variable = matcher.group(1).toUpperCase();
            Long value = Long.parseLong(matcher.group(3));
            model.setConstraint(variable, value);
        }
    }

    private void detectProblemType(String text, ProblemModel model) {

    String lower = text.toLowerCase();

    if (lower.contains("sort")) {
        model.setProblemType("SORTING");

    } else if (lower.contains("search")) {
        model.setProblemType("SEARCHING");

    } else if (lower.contains("shortest path")) {
        model.setProblemType("GRAPH");

    } else if (lower.contains("graph")) {
        model.setProblemType("GRAPH");

    } else if (lower.contains("range query") || lower.contains("range queries")) {
        model.setProblemType("RANGE_QUERY");

    } else {
        model.setProblemType("UNKNOWN");
    }
}
}