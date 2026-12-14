package pl.put.poznan.transformer.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LineComparisonStrategy implements ComparisonStrategy {

    @Override
    public List<String> compare(String text1, String text2) {
        Objects.requireNonNull(text1, "text1 nie może być null");
        Objects.requireNonNull(text2, "text2 nie może być null");

        String[] lines1 = text1.split("\\R", -1);
        String[] lines2 = text2.split("\\R", -1);

        List<String> differences = new ArrayList<>();

        int maxLines = Math.max(lines1.length, lines2.length);

        for (int i = 0; i < maxLines; i++) {
            String line1 = i < lines1.length ? lines1[i] : "";
            String line2 = i < lines2.length ? lines2[i] : "";

            if (i >= lines1.length || i >= lines2.length || !line1.equals(line2)) {
                differences.add(
                        "Linia " + (i + 1) +
                                "\nTekst 1: " + line1 +
                                "\nTekst 2: " + line2
                );
            }
        }

        return differences;
    }
}
