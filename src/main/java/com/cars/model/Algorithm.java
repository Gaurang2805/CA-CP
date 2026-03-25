package com.cars.model;

public class Algorithm {

    private String name;
    private String category;
    private String timeComplexity;

    public Algorithm(String name, String category, String timeComplexity) {
        this.name = name;
        this.category = category;
        this.timeComplexity = timeComplexity;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getTimeComplexity() {
        return timeComplexity;
    }
}