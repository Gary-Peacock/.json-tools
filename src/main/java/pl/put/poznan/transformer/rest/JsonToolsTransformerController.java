package pl.put.poznan.transformer.rest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import pl.put.poznan.transformer.logic.JsonTransformer;

import java.util.Arrays;


@RestController
@RequestMapping("/transform")
public class JsonToolsTransformerController {

    private static final Logger logger = LoggerFactory.getLogger(JsonToolsTransformerController.class);

    @RequestMapping(method = RequestMethod.POST, consumes = "application/json", produces = "application/json")
    public String transform(@RequestBody String json,
                              @RequestParam(value="transforms", defaultValue="minify") String[] transforms) {

        // log the parameters
        logger.debug(json);
        logger.debug(Arrays.toString(transforms));

        // perform the transformation, you should run your logic here, below is just a silly example
        JsonTransformer transformer = new JsonTransformer(transforms);
        return transformer.transform(json);
    }
}


