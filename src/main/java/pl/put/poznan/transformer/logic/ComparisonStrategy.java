package pl.put.poznan.transformer.logic;

import java.util.List;

public interface ComparisonStrategy {
    List<String> compare(String text1, String text2);
}
