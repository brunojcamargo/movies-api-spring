package org.example.repository;

import org.example.model.ImdbMovie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImdbMovieRepository extends JpaRepository<ImdbMovie, String> {

}
