package pl.put.poznan.transformer.rest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.put.poznan.transformer.logic.JsonTransformer;

import java.util.Arrays;


@RestController
public class JsonToolsTransformerController {

    private static final Logger logger = LoggerFactory.getLogger(JsonToolsTransformerController.class);

    @RequestMapping(value = "/transform", method = RequestMethod.POST, consumes = "application/json", produces = "application/json")
    public ResponseEntity<String> transform(@RequestBody String json,
                              @RequestParam(value="transforms", defaultValue="minify") String[] transforms) {

        // log the parameters
        logger.debug(json);
        logger.debug(Arrays.toString(transforms));
        //To do:
        //invalid input handling

        // silly example test code
        JsonTransformer transformer = new JsonTransformer(transforms);
        return ResponseEntity.ok(transformer.transform(json));
    }
}
