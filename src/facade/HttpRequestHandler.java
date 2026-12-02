package facade;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class HttpRequestHandler {

    public HttpURLConnection sendGetRequest(
            String urlString) throws IOException {

        try {
            // Convert String into URL
            URL url = URI.create(urlString).toURL();

            // Allow only HTTP and HTTPS
            if (!url.getProtocol().equals("http")
                    && !url.getProtocol().equals("https")) {

                throw new IOException("Invalid URL protocol");
            }

            // Create HTTP connection
            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            // Set HTTP request method
            connection.setRequestMethod("GET");

            // Set connection and reading timeout
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // Request JSON data
            connection.setRequestProperty(
                    "Accept", "application/json");

            return connection;

        } catch (IllegalArgumentException e) {
            throw new IOException("Invalid URL: " + urlString, e);
        }
    }
}
