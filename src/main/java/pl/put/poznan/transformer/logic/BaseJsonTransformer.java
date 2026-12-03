package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Bazowa implementacja transformera walidująca poprawność wejściowego JSON-a.
 */
public class BaseJsonTransformer implements Transformer {

    /**
     * Mapper biblioteki Jackson używany do walidacji składni JSON.
     */
    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Sprawdza poprawność składniową wejściowego JSON-a i zwraca go bez zmian.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return zwalidowany tekst w formacie JSON
     * @throws JsonProcessingException gdy wejściowy tekst nie jest poprawnym JSON-em
     */
    @Override
    public String transform(String json) throws JsonProcessingException {
        if (json == null || json.isBlank()) {
            throw new IllegalArgumentException("JSON nie może być pusty");
        }
        mapper.readTree(json);
        return json;
    }
}