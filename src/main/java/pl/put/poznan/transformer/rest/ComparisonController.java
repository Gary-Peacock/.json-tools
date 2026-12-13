package pl.put.poznan.transformer.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.transformer.logic.Comparison;
import pl.put.poznan.transformer.logic.LineComparisonStrategy;

import java.util.List;
import java.util.Map;

@RestController
public class ComparisonController {

    private final Comparison comparison = new Comparison(new LineComparisonStrategy());

    @PostMapping(value = "/compare", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Map<String, Object>> compare(@RequestBody CompareRequest request) {
        if (request == null || request.getFirstJson() == null || request.getSecondJson() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Wymagane są pola firstJson oraz secondJson"));
        }

        List<String> differences = comparison.compare(request.getFirstJson(), request.getSecondJson());
        return ResponseEntity.ok(Map.of("equal", differences.isEmpty(), "differences", differences));
    }
}
