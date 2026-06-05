package com.sochtech.movie_watch_list.movie.controller;

import com.sochtech.movie_watch_list.movie.model.Movie;
import com.sochtech.movie_watch_list.movie.service.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {


    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable long id) {
        Movie movie = movieService.getsMovieById(id);
        if (movie != null)
            return ResponseEntity.ok(movie);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<Movie> getMovieByTitle(@PathVariable String title) {
        Movie movie = movieService.getsMovieByTitle(title);
        if (movie != null)
            return ResponseEntity.ok(movie);
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<String> addMovie(@RequestBody Movie movie) {
        movieService.addMovie(movie);
        return new ResponseEntity<>("Movie added successfully",HttpStatus.CREATED);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<String> deleteMovieById(@PathVariable long id) {
        Movie movie = movieService.deleteMovieById(id);
        if (movie != null)
            return ResponseEntity.ok("Movie deleted successfully");
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/title/{title}")
    public ResponseEntity<String> deleteMovieByTitle(@PathVariable String title) {
        Movie movie = movieService.deleteMovieByTitle(title);
        if (movie != null)
            return ResponseEntity.ok("Movie deleted successfully");
        return ResponseEntity.notFound().build();
    }

    // @PutMapping("/movies/id/{id}")
    @RequestMapping(value = "/id/{id}", method = RequestMethod.PUT)
    public ResponseEntity<String> updateMovieById(@PathVariable long id, @RequestBody Movie updatedMovie) {
        Movie updated = movieService.updateMovieById(id, updatedMovie);
        if (updated != null) {
            return ResponseEntity.ok("Movie updated successfully");
        }
        return ResponseEntity.notFound().build();
    }

    // @PutMapping("/movies/title/{title}")
    @RequestMapping(value = "/title/{title}", method = RequestMethod.PUT)
    public ResponseEntity<String> updateMovieByTitle(@PathVariable String title, @RequestBody Movie updatedMovie) {
        Movie updated = movieService.updateMovieByTitle(title, updatedMovie);
        if (updated != null) {
            return ResponseEntity.ok("Movie updated successfully");
        }
        return ResponseEntity.notFound().build();
    }
}
