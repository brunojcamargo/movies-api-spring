package org.example.util;

import org.example.dto.MovieResponseDTO;
import org.example.model.Movie;

public class Mapper {

    public static MovieResponseDTO toMovieResponseDTO(Movie m) {
        if (m == null) return null;
        return new MovieResponseDTO(m.getId(), m.getTitle(), m.getDescription(), m.getReleaseYear(), m.getRating());
    }
}
