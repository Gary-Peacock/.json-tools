package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Abstrakcyjna klasa bazowa dla wszystkich dekoratorów transformujących JSON.
 */
public abstract class JsonDecorator implements Transformer {

    /**
     * Opakowywany obiekt transformera, na którego wyniku operuje dekorator.
     */
    protected final Transformer wrappedTransformer;

    /**
     * Mapper biblioteki Jackson wykorzystywany do przetwarzania struktury JSON.
     */
    protected final ObjectMapper mapper = new ObjectMapper();

    /**
     * Tworzy nowy dekorator opakowujący podany transformer.
     *
     * @param wrappedTransformer obiekt transformera do udekorowania
     */
    public JsonDecorator(Transformer wrappedTransformer) {
        this.wrappedTransformer = wrappedTransformer;
    }

    /**
     * Deleguje transformację do opakowywanego obiektu.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return wynik transformacji opakowywanego obiektu
     * @throws JsonProcessingException gdy tekst nie jest poprawnym JSON-em
     */
    @Override
    public String transform(String json) throws JsonProcessingException {
        return wrappedTransformer.transform(json);
    }
}