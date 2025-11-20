package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.ImdbMovie;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

@Service
public class OmdbClientService {

    private final String apiKey;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public OmdbClientService(@Value("${omdb.api.key:}") String apiKey, ObjectMapper objectMapper) {
        this.apiKey = apiKey;
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newHttpClient();
    }

    public Optional<ImdbMovie> fetchByImdbId(String imdbId) {
        if (apiKey == null || apiKey.isBlank()) {
            return Optional.empty();
        }
        try {
            String url = String.format("http://www.omdbapi.com/?i=%s&apikey=%s&plot=full", imdbId, apiKey);
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            HttpResponse<String> resp = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() != 200) return Optional.empty();

            String body = resp.body();
            JsonNode root = objectMapper.readTree(body);
            if (root.has("Response") && root.get("Response").asText().equalsIgnoreCase("False")) {
                return Optional.empty();
            }

            ImdbMovie im = new ImdbMovie();
            im.setImdbId(imdbId);
            im.setRawJson(body);
            return Optional.of(im);

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
}
