package pl.put.poznan.transformer.logic;

import java.util.List;

public class Comparison {
    private final ComparisonStrategy strategy;

    public Comparison(ComparisonStrategy strategy) {
        this.strategy = strategy;
    }

    public List<String> compare(String first, String second) {
        return strategy.compare(first, second);
    }
}
