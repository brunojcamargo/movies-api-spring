package org.example.service;

import org.example.model.ImdbMovie;
import org.example.repository.ImdbMovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ImdbFetchService {

    private static final Logger log = LoggerFactory.getLogger(ImdbFetchService.class);
    private final ImdbMovieRepository imdbRepo;
    private final OmdbClientService omdbClient;

    public ImdbFetchService(ImdbMovieRepository imdbRepo, OmdbClientService omdbClient) {
        this.imdbRepo = imdbRepo;
        this.omdbClient = omdbClient;
    }

    @Async("imdbExecutor")
    public void fetchAndSaveIfMissing(String imdbId) {
        try {
            if (imdbId == null || imdbId.isBlank()) return;

            Optional<ImdbMovie> exists = imdbRepo.findById(imdbId);
            if (exists.isPresent()) return;

            Optional<ImdbMovie> fetched = omdbClient.fetchByImdbId(imdbId);

            fetched.ifPresent(imdbRepo::save);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
