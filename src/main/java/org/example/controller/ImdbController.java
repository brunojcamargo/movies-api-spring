package org.example.controller;

import org.example.model.ImdbMovie;
import org.example.repository.ImdbMovieRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/imdb")
public class ImdbController {

    private final ImdbMovieRepository repo;

    public ImdbController(ImdbMovieRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/{imdbId}")
    public ResponseEntity<ImdbMovie> get(String imdbId) {
        Optional<ImdbMovie> m = repo.findById(imdbId);
        return m.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
