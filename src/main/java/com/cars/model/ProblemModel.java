package com.cars.model;

import java.util.HashMap;
import java.util.Map;

public class ProblemModel {

    private boolean isSorted;

    private Map<String, Long> constraints;
    private String problemType;

    public boolean isSorted() {
    return isSorted;
}

    public void setSorted(boolean sorted) {
        isSorted = sorted;
    }

    public ProblemModel() {
        this.constraints = new HashMap<>();
    }

    // Add constraint like N -> 100000
    public void setConstraint(String key, Long value) {
        constraints.put(key, value);
    }

    public Long getConstraint(String key) {
        return constraints.get(key);
    }

    public Map<String, Long> getAllConstraints() {
        return constraints;
    }

    public String getProblemType() {
        return problemType;
    }

    public void setProblemType(String problemType) {
        this.problemType = problemType;
    }
}