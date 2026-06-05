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

    @PostMapping
    public ResponseEntity<String> addMovie(@RequestBody Movie movie) {
        movieService.addMovie(movie);
        return new ResponseEntity<>("Movie added successfully",HttpStatus.CREATED);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable long id) {
        Movie movie = movieService.getMovieById(id);
        if (movie != null)
            return new ResponseEntity<>(movie, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<Movie> getMovieByTitle(@PathVariable String title) {
        Movie movie = movieService.getMovieByTitle(title);
        if (movie != null)
            return new ResponseEntity<>(movie, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/id/{id}")
    public ResponseEntity<String> deleteMovieById(@PathVariable long id) {
        boolean deleted = movieService.deleteMovieById(id);

        if (deleted)
            return ResponseEntity.ok("Movie deleted successfully");
        return new  ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/title/{title}")
    public ResponseEntity<String> deleteMovieByTitle(@PathVariable String title) {
        boolean deleted = movieService.deleteMovieByTitle(title);
        if (deleted)
            return ResponseEntity.ok("Movie deleted successfully");
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // @PutMapping("/movies/id/{id}")
    @RequestMapping(value = "/id/{id}", method = RequestMethod.PUT)
    public ResponseEntity<String> updateMovieById(@PathVariable long id, @RequestBody Movie updatedMovie) {
        boolean updated = movieService.updateMovieById(id, updatedMovie);
        if (updated) {
            return new ResponseEntity<>("Movie updated successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // @PutMapping("/movies/title/{title}")
    @RequestMapping(value = "/title/{title}", method = RequestMethod.PUT)
    public ResponseEntity<String> updateMovieByTitle(@PathVariable String title, @RequestBody Movie updatedMovie) {
        boolean updated = movieService.updateMovieByTitle(title, updatedMovie);
        if (updated) {
            return new ResponseEntity<>("Movie updated successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
