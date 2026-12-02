package facade;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.JsonGenerator;

import java.io.IOException;
import java.io.StringWriter;

public class JsonDataParser {

    public String extractAttribute(
            String json,
            String attributeName) throws IOException {

        JsonFactory factory = new JsonFactory();

        try (JsonParser parser = factory.createParser(json)) {

            // Read JSON tokens one by one
            while (parser.nextToken() != null) {

                // Check whether the attribute name matches
                if (parser.currentToken() == JsonToken.FIELD_NAME
                        && attributeName.equals(parser.currentName())) {

                    // Move to the attribute value
                    JsonToken valueToken = parser.nextToken();

                    // Handle JSON objects and arrays
                    if (valueToken == JsonToken.START_OBJECT
                            || valueToken == JsonToken.START_ARRAY) {

                        StringWriter writer = new StringWriter();

                        try (JsonGenerator generator =
                                     factory.createGenerator(writer)) {

                            generator.copyCurrentStructure(parser);
                        }

                        return writer.toString();
                    }

                    // Return the first matching value
                    return parser.getText();
                }
            }
        }

        // Attribute does not exist
        throw new IllegalArgumentException(
                "Attribute not found: " + attributeName);
    }
}