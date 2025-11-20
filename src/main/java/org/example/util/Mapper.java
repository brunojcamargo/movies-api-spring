package org.example.util;

import org.example.dto.MovieResponseDTO;
import org.example.model.Movie;

public class Mapper {

    public static MovieResponseDTO toMovieResponseDTO(Movie m) {
        if (m == null) return null;

        MovieResponseDTO dto = new MovieResponseDTO();
        dto.setId(m.getId());
        dto.setTitle(m.getTitle());
        dto.setDescription(m.getDescription());
        dto.setReleaseYear(m.getReleaseYear());
        dto.setRating(m.getRating());
        dto.setImdbId(m.getImdbId());
        return dto;
    }
}
