package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Dekorator minifikujący JSON, czyli usuwający zbędne białe znaki.
 */
public class JsonMinifier extends JsonDecorator {

    /**
     * Tworzy dekorator minifikujący wynik podanego transformera.
     *
     * @param wrappedTransformer obiekt transformera do udekorowania
     */
    public JsonMinifier(Transformer wrappedTransformer) {
        super(wrappedTransformer);
        mapper.enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
    }

    /**
     * Zwraca JSON zapisany w jednej linii, bez zbędnych białych znaków.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return zminifikowany JSON
     * @throws JsonProcessingException gdy tekst nie jest poprawnym JSON-em
     */
    @Override
    public String transform(String json) throws JsonProcessingException {
        JsonNode tree = mapper.readTree(super.transform(json));
        return mapper.writeValueAsString(tree);
    }
}