package facade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;

public class HttpResponseHandler {

    public String getResponse(
            HttpURLConnection connection) throws IOException {

        try {
            // Get HTTP status code
            int statusCode = connection.getResponseCode();

            // Check whether the request was successful
            if (statusCode < 200 || statusCode >= 300) {
                throw new IOException(
                        "HTTP request failed: " + statusCode);
            }

            // Read the API response
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            connection.getInputStream(),
                            StandardCharsets.UTF_8))) {

                StringBuilder response = new StringBuilder();
                String line;

                // Read response line by line
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                // Return complete JSON response
                return response.toString();
            }

        } finally {
            // Close the HTTP connection
            connection.disconnect();
        }
    }
}