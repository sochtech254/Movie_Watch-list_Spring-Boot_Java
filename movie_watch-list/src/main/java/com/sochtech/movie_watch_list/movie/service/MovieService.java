package com.sochtech.movie_watch_list.movie.service;

import com.sochtech.movie_watch_list.movie.model.Movie;

import java.util.List;

public interface MovieService {
    List<Movie> getAllMovies();
    Movie getsMovieById(long id);
    Movie getsMovieByTitle(String Title);
    void addMovie(Movie movie);
    Movie deleteMovieById(long id);
    Movie deleteMovieByTitle(String title);
    Movie updateMovieById(long id, Movie updatedMovie);
    Movie updateMovieByTitle(String title, Movie updatedMovie);
}
