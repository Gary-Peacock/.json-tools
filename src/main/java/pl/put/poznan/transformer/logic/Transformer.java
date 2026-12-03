package pl.put.poznan.transformer.logic;

import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interfejs definiujący wspólną operację transformacji tekstu w formacie JSON.
 */
public interface Transformer {

    /**
     * Przekształca podany ciąg znaków w formacie JSON.
     *
     * @param json wejściowy tekst w formacie JSON
     * @return przekształcony tekst w formacie JSON
     * @throws JsonProcessingException gdy wejściowy tekst nie jest poprawnym JSON-em
     */
    String transform(String json) throws JsonProcessingException;
}