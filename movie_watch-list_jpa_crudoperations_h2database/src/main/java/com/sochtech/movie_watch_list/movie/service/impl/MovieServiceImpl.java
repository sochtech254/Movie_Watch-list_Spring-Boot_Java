package com.sochtech.movie_watch_list.movie.service.impl;

import com.sochtech.movie_watch_list.movie.model.Movie;
import com.sochtech.movie_watch_list.movie.repository.MovieRepository;
import com.sochtech.movie_watch_list.movie.service.MovieService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService
{
    MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    @Override
    public Movie getMovieByTitle(String Title) {
        return movieRepository.findByTitle(Title);
    }

    @Override
    public void addMovie(Movie movie) {
        movieRepository.save(movie);
    }

    @Override
    public boolean deleteMovieById(Long id) {
        try {
            movieRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteMovieByTitle(String title) {
        try {
            movieRepository.deleteByTitle(title);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean updateMovieById(Long id, Movie updatedMovie) {
        Optional<Movie> optionalMovie = movieRepository.findById(id);
        if (optionalMovie.isPresent()) {
            Movie movie = optionalMovie.get();
            movie.setTitle(updatedMovie.getTitle());
            movie.setDescription(updatedMovie.getDescription());
            movieRepository.save(movie);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateMovieByTitle(String title, Movie updatedMovie) {
        Optional<Movie> optionalMovie = Optional.ofNullable(movieRepository.findByTitle(title));
        if (optionalMovie.isPresent()) {
            Movie movie = optionalMovie.get();
            movie.setTitle(updatedMovie.getTitle());
            movie.setDescription(updatedMovie.getDescription());
            movieRepository.save(movie);
            return true;
        }
        return false;
    }
}


