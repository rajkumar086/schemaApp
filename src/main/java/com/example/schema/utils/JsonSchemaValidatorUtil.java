package com.example.schema.utils;

import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
@Slf4j
public class JsonSchemaValidatorUtil {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static JsonSchema schema;

    static {
        try (InputStream is =
                     JsonSchemaValidatorUtil.class
                             .getResourceAsStream("/schemas/BOS_SUMMARY_JSON_SCHEMA_v06.json")) {

            JsonSchemaFactory factory =
                    JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7);

            schema = factory.getSchema(is);

        } catch (Exception e) {
            log.error("Json is invalid : {}", e.getMessage());
//            throw new RuntimeException(e);
        }
    }

    public static void validate(File file) throws IOException {

        JsonNode node = mapper.readTree(file);
        Set<ValidationMessage> errors = schema.validate(node);

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(errors.toString());
        }
    }
}
