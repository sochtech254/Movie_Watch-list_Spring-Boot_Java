package com.sochtech.movie_watch_list.movie.service;

import com.sochtech.movie_watch_list.movie.model.Movie;

import java.util.List;

public interface MovieService {
    List<Movie> getAllMovies();
    void addMovie(Movie movie);
    Movie getMovieById(Long id);
    Movie getMovieByTitle(String Title);
    boolean deleteMovieById(Long id);
    boolean deleteMovieByTitle(String title);
    boolean updateMovieById(Long id, Movie updatedMovie);
    boolean updateMovieByTitle(String title, Movie updatedMovie);
}
