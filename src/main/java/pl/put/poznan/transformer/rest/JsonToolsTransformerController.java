package pl.put.poznan.transformer.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.put.poznan.transformer.logic.*;

import java.util.Arrays;
import java.util.List;

/**
 * Kontroler REST udostępniający operacje transformacji oraz porównywania struktur JSON.
 */
@RestController
public class JsonToolsTransformerController {

    /**
     * Logger rejestrujący żądania przychodzące do kontrolera oraz błędy przetwarzania.
     */
    private static final Logger logger = LoggerFactory.getLogger(JsonToolsTransformerController.class);

    /**
     * Przetwarza wejściowy JSON za pomocą klass dekoratorów.
     *
     * @param json        wejściowy tekst w formacie JSON
     * @param transforms  tablica nazw transformacji do wykonania w zadanej kolejności
     * @param includeKeys lista kluczy do zachowania
     * @param excludeKeys lista kluczy do usunięcia
     * @return odpowiedź HTTP zawierająca przekształcony JSON lub komunikat błędu
     */
    @RequestMapping(value = "/transform", method = RequestMethod.POST, consumes = "application/json", produces = "application/json")
    public ResponseEntity<String> transform(
            @RequestBody(required = false) String json,
            @RequestParam(value = "transforms", defaultValue = "") String[] transforms,
            @RequestParam(value = "include", required = false) List<String> includeKeys,
            @RequestParam(value = "exclude", required = false) List<String> excludeKeys) {

        logger.info("Otrzymano żądanie transformacji: {}", Arrays.toString(transforms));
        logger.debug("JSON wejściowy: {}", json);

        try {
            Transformer transformer = new BaseJsonTransformer();

            for (String t : transforms) {
                switch (t.trim().toLowerCase()) {
                    case "minify":
                        transformer = new JsonMinifier(transformer);
                        break;
                    case "maximize":
                        transformer = new JsonMaximizer(transformer);
                        break;
                    case "include":
                        transformer = new IncludeKeysDecorator(transformer, includeKeys);
                        break;
                    case "exclude":
                        transformer = new ExcludeKeysDecorator(transformer, excludeKeys);
                        break;
                    case "":
                        break;
                    default:
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\": \"Nieznana transformacja: " + t + "\"}");
                }
            }

            String result = transformer.transform(json);
            logger.debug("JSON wyjściowy: {}", result);
            return ResponseEntity.ok(result);

        } catch (JsonProcessingException | IllegalArgumentException e) {
            logger.warn("Błąd walidacji lub przetwarzania JSON: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{\"error\": \"Niepoprawny format JSON\"}");
        }
    }

    /**
     * Porównuje dwa dokumenty JSON przekazane w ciele żądania.
     *
     * @param request obiekt zawierający dwa teksty w formacie JSON do porównania
     * @return odpowiedź HTTP z informacją o identyczności struktur lub komunikatem błędu
     */
    @RequestMapping(value = "/compare", method = RequestMethod.POST, consumes = "application/json", produces = "application/json")
    public ResponseEntity<String> compare(@RequestBody CompareRequest request) {
        if (request == null || request.getFirstJson() == null || request.getSecondJson() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\": \"Wymagane są pola firstJson oraz secondJson\"}");
        }

        logger.debug("Compare request received");

        boolean areEqual = request.getFirstJson().equals(request.getSecondJson());
        return ResponseEntity.ok(String.format("{\"equal\": %b}", areEqual));
    }
}