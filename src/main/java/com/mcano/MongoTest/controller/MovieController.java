package com.mcano.MongoTest.controller;

import com.mcano.MongoTest.model.Movie;
import com.mcano.MongoTest.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*") // Para permitir CORS si tienes frontend
public class MovieController {

    @Autowired
    private MovieService movieService;

    // GET /api/movies - Obtener todas las películas (con paginación)
    @GetMapping
    public ResponseEntity<Page<Movie>> getAllMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Movie> movies = movieService.getAllMovies(pageable);
        return ResponseEntity.ok(movies);
    }

    // GET /api/movies/{id} - Obtener película por ID
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable String id) {
        Optional<Movie> movie = movieService.getMovieById(id);
        return movie.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/movies/search/title?q=titulo - Buscar por título
    @GetMapping("/search/title")
    public ResponseEntity<List<Movie>> searchByTitle(@RequestParam String q) {
        List<Movie> movies = movieService.searchByTitle(q);
        return ResponseEntity.ok(movies);
    }

    // GET /api/movies/search/genre?q=genero - Buscar por género
    @GetMapping("/search/genre")
    public ResponseEntity<List<Movie>> searchByGenre(@RequestParam String q) {
        List<Movie> movies = movieService.searchByGenre(q);
        return ResponseEntity.ok(movies);
    }

    // GET /api/movies/search/year?q=2020 - Buscar por año
    @GetMapping("/search/year")
    public ResponseEntity<List<Movie>> searchByYear(@RequestParam Integer q) {
        List<Movie> movies = movieService.searchByYear(q);
        return ResponseEntity.ok(movies);
    }

    // GET /api/movies/search/rating?min=7.0 - Buscar por rating mínimo
    @GetMapping("/search/rating")
    public ResponseEntity<List<Movie>> searchByRating(@RequestParam Double min) {
        List<Movie> movies = movieService.searchByMinRating(min);
        return ResponseEntity.ok(movies);
    }

    // POST /api/movies - Crear nueva película
    @PostMapping
    public ResponseEntity<Movie> createMovie(@RequestBody Movie movie) {
        Movie savedMovie = movieService.createMovie(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMovie);
    }

    // PUT /api/movies/{id} - Actualizar película
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable String id, @RequestBody Movie movie) {
        movie.setId(id);
        Movie updatedMovie = movieService.updateMovie(movie);
        return ResponseEntity.ok(updatedMovie);
    }

    // DELETE /api/movies/{id} - Eliminar película
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable String id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/movies/count - Contar total de películas
    @GetMapping("/count")
    public ResponseEntity<Long> countMovies() {
        long count = movieService.countMovies();
        return ResponseEntity.ok(count);
    }
}
