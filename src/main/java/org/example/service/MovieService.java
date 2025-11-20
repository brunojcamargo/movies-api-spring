package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.MovieRequestDTO;
import org.example.dto.MovieResponseDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.ImdbMovie;
import org.example.model.Movie;
import org.example.repository.ImdbMovieRepository;
import org.example.repository.MovieRepository;
import org.example.util.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class MovieService {

    private static final Logger log = LoggerFactory.getLogger(MovieService.class);

    private final MovieRepository repo;
    private final ImdbFetchService imdbFetchService;
    private final ImdbMovieRepository imdbMovieRepo;
    private final ObjectMapper objectMapper;

    public MovieService(MovieRepository repo,
                        ImdbFetchService imdbFetchService,
                        ImdbMovieRepository imdbMovieRepo,
                        ObjectMapper objectMapper) {
        this.repo = repo;
        this.imdbFetchService = imdbFetchService;
        this.imdbMovieRepo = imdbMovieRepo;
        this.objectMapper = objectMapper;
    }

    public MovieResponseDTO create(MovieRequestDTO dto) {
        Movie m = new Movie();
        m.setTitle(dto.getTitle());
        m.setDescription(dto.getDescription());
        m.setReleaseYear(dto.getReleaseYear());
        m.setRating(dto.getRating());
        m.setImdbId(dto.getImdbId());

        Movie saved = repo.save(m);

        if (saved.getImdbId() != null && !saved.getImdbId().isBlank()) {
            log.info("Disparando fetch assíncrono para imdbId={}", saved.getImdbId());
            imdbFetchService.fetchAndSaveIfMissing(saved.getImdbId());
        }

        return enrichWithImdb(saved);
    }

    public List<MovieResponseDTO> findAll() {
        return repo.findAll()
                .stream()
                .map(this::enrichWithImdb)
                .collect(Collectors.toList());
    }

    public MovieResponseDTO findById(Long id) {
        Movie m = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
        return enrichWithImdb(m);
    }

    public MovieResponseDTO update(Long id, MovieRequestDTO dto) {
        Movie m = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));

        m.setTitle(dto.getTitle());
        m.setDescription(dto.getDescription());
        m.setReleaseYear(dto.getReleaseYear());
        m.setRating(dto.getRating());
        m.setImdbId(dto.getImdbId());

        Movie updated = repo.save(m);

        if (updated.getImdbId() != null && !updated.getImdbId().isBlank()) {
            log.info("Disparando fetch assíncrono (update) para imdbId={}", updated.getImdbId());
            imdbFetchService.fetchAndSaveIfMissing(updated.getImdbId());
        }

        return enrichWithImdb(updated);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Movie not found with id " + id);
        }
        repo.deleteById(id);
    }

    // ------------ helper privado ------------

    private MovieResponseDTO enrichWithImdb(Movie m) {
        MovieResponseDTO dto = Mapper.toMovieResponseDTO(m);

        String imdbId = m.getImdbId();
        if (imdbId != null && !imdbId.isBlank()) {
            Optional<ImdbMovie> imdbOpt = imdbMovieRepo.findById(imdbId);
            imdbOpt.ifPresent(imdb -> {
                String rawJson = imdb.getRawJson();
                if (rawJson != null && !rawJson.isBlank()) {
                    try {
                        Map<String, Object> imdbMap =
                                objectMapper.readValue(rawJson, new TypeReference<Map<String, Object>>() {});
                        dto.setImdb(imdbMap);
                    } catch (Exception e) {
                        log.warn("Falha ao parsear rawJson do imdbId={}: {}", imdbId, e.getMessage());
                    }
                }
            });
        }

        return dto;
    }
}
