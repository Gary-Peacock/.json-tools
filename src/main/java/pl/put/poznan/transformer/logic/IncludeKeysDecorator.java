package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Dekorator pozostawiający w strukturze JSON wyłącznie wskazane własności.
 */
public class IncludeKeysDecorator extends JsonDecorator {

    /**
     * Logger rejestrujący przebieg filtrowania.
     */
    private static final Logger logger = LoggerFactory.getLogger(IncludeKeysDecorator.class);

    /**
     * Zbiór nazw kluczy, które mają zostać zachowane w wynikowym JSON-ie.
     */
    private final Set<String> keysToInclude;

    /**
     * Tworzy dekorator zachowujący tylko wybrane klucze.
     *
     * @param wrappedTransformer obiekt transformera do udekorowania
     * @param keys               lista kluczy do zachowania
     */
    public IncludeKeysDecorator(Transformer wrappedTransformer, List<String> keys) {
        super(wrappedTransformer);
        this.keysToInclude = keys != null ? new HashSet<>(keys) : new HashSet<>();
    }

    /**
     * Filtruje strukturę JSON, usuwając wszystkie własności poza wskazanymi.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return przefiltrowany JSON zawierający wyłącznie wybrane klucze
     * @throws JsonProcessingException gdy wejściowy tekst nie jest poprawnym JSON-em
     */
    @Override
    public String transform(String json) throws JsonProcessingException {
        String baseResult = super.transform(json);
        logger.info("Filtrowanie include dla kluczy: {}", keysToInclude);
        logger.debug("JSON wejsciowy: {}", baseResult);

        JsonNode root = mapper.readTree(baseResult);
        JsonNode filtered = filterNode(root);

        String result = mapper.writeValueAsString(filtered);
        logger.debug("JSON wyjsciowy: {}", result);
        return result;
    }

    /**
     * Rekurencyjnie filtruje węzeł drzewa JSON.
     *
     * @param node aktualnie przetwarzany węzeł JSON
     * @return przefiltrowany węzeł JSON
     */
    private JsonNode filterNode(JsonNode node) {
        if (node.isObject()) {
            ObjectNode result = mapper.createObjectNode();
            var fields = node.fields();

            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> entry = fields.next();
                if (keysToInclude.contains(entry.getKey())) {
                    result.set(entry.getKey(), filterNode(entry.getValue()));
                }
            }
            return result;
        }

        if (node.isArray()) {
            ArrayNode result = mapper.createArrayNode();
            for (JsonNode element : node) {
                result.add(filterNode(element));
            }
            return result;
        }

        return node;
    }
}