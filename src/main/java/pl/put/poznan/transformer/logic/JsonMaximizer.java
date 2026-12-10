package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Dekorator przywracający pełny, czytelny zapis JSON (z wcięciami i nowymi liniami).
 */
public class JsonMaximizer extends JsonDecorator {

    /**
     * Tworzy dekorator formatujący wynik podanego transformera.
     *
     * @param wrappedTransformer obiekt transformera do udekorowania
     */
    public JsonMaximizer(Transformer wrappedTransformer) {
        super(wrappedTransformer);
        mapper.enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
    }

    /**
     * Zwraca JSON sformatowany z wcięciami.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return sformatowany JSON
     * @throws JsonProcessingException gdy tekst nie jest poprawnym JSON-em
     */
    @Override
    public String transform(String json) throws JsonProcessingException {
        JsonNode tree = mapper.readTree(super.transform(json));
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(tree);
    }
}