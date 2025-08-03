package com.mcano.MongoTest.repository;

import com.mcano.MongoTest.model.Movie;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovieRepository extends MongoRepository<Movie, String> {

    // Buscar por título (case insensitive)
    List<Movie> findByTitleContainingIgnoreCase(String title);

    // Buscar por género
    List<Movie> findByGenresContaining(String genre);

    // Buscar por año
    List<Movie> findByYear(Integer year);

    // Query personalizada para buscar por rating mínimo
    @Query("{'imdb.rating': {$gte: ?0}}")
    List<Movie> findByMinimumRating(Double minRating);
}
