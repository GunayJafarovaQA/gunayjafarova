package utils;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RawHttp {

    private static final HttpClient client = HttpClient.newHttpClient();

    public record RawResponse(int statusCode, String body) {
    }

    public static RawResponse get(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new RawResponse(response.statusCode(), response.body());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("GET sorğusu uğursuz oldu: " + url, e);
        }
    }

    public static RawResponse put(String url, String bearerToken, String jsonBody) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + bearerToken)
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new RawResponse(response.statusCode(), response.body());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("PUT sorğusu uğursuz oldu: " + url, e);
        }
    }
}