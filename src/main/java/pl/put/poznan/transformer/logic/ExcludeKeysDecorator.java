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
 * Dekorator usuwający ze struktury JSON wskazane własności.
 */
public class ExcludeKeysDecorator extends JsonDecorator {

    /**
     * Logger rejestrujący przebieg filtrowania.
     */
    private static final Logger logger = LoggerFactory.getLogger(ExcludeKeysDecorator.class);

    /**
     * Zbiór nazw kluczy, które mają zostać usunięte z wynikowego JSON-a.
     */
    private final Set<String> keysToExclude;

    /**
     * Tworzy dekorator usuwający wybrane klucze.
     *
     * @param wrappedTransformer obiekt transformera do udekorowania
     * @param keys               lista kluczy do usunięcia
     */
    public ExcludeKeysDecorator(Transformer wrappedTransformer, List<String> keys) {
        super(wrappedTransformer);
        this.keysToExclude = keys != null ? new HashSet<>(keys) : new HashSet<>();
    }

    /**
     * Filtruje strukturę JSON, usuwając wskazane własności.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return przefiltrowany JSON bez wskazanych kluczy
     * @throws JsonProcessingException gdy wejściowy tekst nie jest poprawnym JSON-em
     */
    @Override
    public String transform(String json) throws JsonProcessingException {
        String baseResult = super.transform(json);
        logger.info("Filtrowanie exclude dla kluczy: {}", keysToExclude);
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
                if (!keysToExclude.contains(entry.getKey())) {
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