package org.example.service;

import org.example.dto.MovieRequestDTO;
import org.example.dto.MovieResponseDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Movie;
import org.example.repository.MovieRepository;
import org.example.util.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MovieService {

    private final MovieRepository repo;

    public MovieService(MovieRepository repo) {
        this.repo = repo;
    }

    public MovieResponseDTO create(MovieRequestDTO dto) {
        Movie m = new Movie();
        m.setTitle(dto.getTitle());
        m.setDescription(dto.getDescription());
        m.setReleaseYear(dto.getReleaseYear());
        m.setRating(dto.getRating());

        Movie saved = repo.save(m);
        return Mapper.toMovieResponseDTO(saved);
    }

    public List<MovieResponseDTO> findAll() {
        return repo.findAll().stream().map(Mapper::toMovieResponseDTO).collect(Collectors.toList());
    }

    public MovieResponseDTO findById(Long id) {
        Movie m = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
        return Mapper.toMovieResponseDTO(m);
    }

    public MovieResponseDTO update(Long id, MovieRequestDTO dto) {
        Movie m = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
        m.setTitle(dto.getTitle());
        m.setDescription(dto.getDescription());
        m.setReleaseYear(dto.getReleaseYear());
        m.setRating(dto.getRating());
        Movie updated = repo.save(m);
        return Mapper.toMovieResponseDTO(updated);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Movie not found with id " + id);
        repo.deleteById(id);
    }
}
