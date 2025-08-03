package com.mcano.MongoTest.service;

import com.mcano.MongoTest.model.Movie;
import com.mcano.MongoTest.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    // Obtener todas las películas con paginación
    public Page<Movie> getAllMovies(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }

    // Obtener película por ID
    public Optional<Movie> getMovieById(String id) {
        return movieRepository.findById(id);
    }

    // Buscar películas por título
    public List<Movie> searchByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    // Buscar películas por género
    public List<Movie> searchByGenre(String genre) {
        return movieRepository.findByGenresContaining(genre);
    }

    // Buscar películas por año
    public List<Movie> searchByYear(Integer year) {
        return movieRepository.findByYear(year);
    }

    // Buscar películas con rating mínimo
    public List<Movie> searchByMinRating(Double minRating) {
        return movieRepository.findByMinimumRating(minRating);
    }

    // Crear nueva película
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // Actualizar película
    public Movie updateMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // Eliminar película
    public void deleteMovie(String id) {
        movieRepository.deleteById(id);
    }

    // Contar total de películas
    public long countMovies() {
        return movieRepository.count();
    }
}
