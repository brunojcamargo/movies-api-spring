package org.example.dto;

import java.util.Map;

public class MovieResponseDTO {
    private Long id;
    private String title;
    private String description;
    private Integer releaseYear;
    private Double rating;
    private String imdbId;
    private Map<String, Object> imdb;

    public MovieResponseDTO() {}

    public MovieResponseDTO(Long id, String title, String description,
                            Integer releaseYear, Double rating,
                            String imdbId, Map<String, Object> imdb) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.imdbId = imdbId;
        this.imdb = imdb;
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getImdbId() { return imdbId; }
    public void setImdbId(String imdbId) { this.imdbId = imdbId; }

    public Map<String, Object> getImdb() { return imdb; }
    public void setImdb(Map<String, Object> imdb) { this.imdb = imdb; }
}
