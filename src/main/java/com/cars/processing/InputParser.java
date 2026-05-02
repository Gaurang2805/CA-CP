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

    // Match: N <= 100000 OR N <= 10^5
    Pattern pattern = Pattern.compile("([A-Za-z]+)\\s*(<=|≤)\\s*(\\d+)(\\^\\d+)?");
    Matcher matcher = pattern.matcher(text);

    while (matcher.find()) {

        String variable = matcher.group(1).toUpperCase();
        long base = Long.parseLong(matcher.group(3));

        String powerPart = matcher.group(4);

        long value;

        if (powerPart != null) {
            int power = Integer.parseInt(powerPart.substring(1));
            value = (long) Math.pow(base, power);
        } else {
            value = base;
        }

        model.setConstraint(variable, value);
        }
    }

    private void detectProblemType(String text, ProblemModel model) {

    String lower = text.toLowerCase();

    if (lower.contains("unsorted")) {
        model.setSorted(false);
    } else if (lower.contains("sorted")) {
        model.setSorted(true);
    }


    if (lower.contains("search")) {
        model.setProblemType("SEARCHING");

    } else if (lower.contains("shortest path")) {
        model.setProblemType("GRAPH");

    } else if (lower.contains("graph")) {
        model.setProblemType("GRAPH");

    } else if (lower.contains("range query") || lower.contains("range queries")) {
        model.setProblemType("RANGE_QUERY");

    } else if (lower.contains("sort")) {
        model.setProblemType("SORTING");

    } else {
        model.setProblemType("UNKNOWN");
    }
}
}