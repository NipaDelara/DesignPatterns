package facade;

import java.io.IOException;
import java.net.HttpURLConnection;

public class ApiFacade {

    // Subsystem objects
    private final HttpRequestHandler requestHandler;
    private final HttpResponseHandler responseHandler;
    private final JsonDataParser jsonParser;

    public ApiFacade() {

        // Initialize all subsystems
        requestHandler = new HttpRequestHandler();
        responseHandler = new HttpResponseHandler();
        jsonParser = new JsonDataParser();
    }

    public String getAttributeValueFromJson(
            String urlString,
            String attributeName)
            throws IllegalArgumentException, IOException {

        // Validate URL
        if (urlString == null || urlString.isBlank()) {
            throw new IOException("URL cannot be empty");
        }

        // Validate attribute name
        if (attributeName == null) {
            throw new IllegalArgumentException(
                    "Attribute name cannot be null");
        }

        // Step 1: Create HTTP GET request
        HttpURLConnection connection =
                requestHandler.sendGetRequest(urlString);

        // Step 2: Receive JSON response
        String jsonResponse =
                responseHandler.getResponse(connection);

        // Step 3: Extract and return attribute value
        return jsonParser.extractAttribute(
                jsonResponse, attributeName);
    }
}
