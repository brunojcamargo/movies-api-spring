package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class MovieRequestDTO {

    @NotBlank(message = "title é obrigatório")
    @Size(max = 200, message = "title excede 200 caracteres")
    private String title;

    private String description;

    private Integer releaseYear;

    @Min(value = 0, message = "rating mínimo é 0")
    @Max(value = 10, message = "rating máximo é 10")
    private Double rating;

    private String imdbId;

    public MovieRequestDTO() {}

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
}
