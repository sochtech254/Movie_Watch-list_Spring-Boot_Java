package com.sochtech.movie_watch_list.movie.service.impl;

import com.sochtech.movie_watch_list.movie.model.Movie;
import com.sochtech.movie_watch_list.movie.service.MovieService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final List<Movie> movies = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public List<Movie> getAllMovies() {
        return movies;
    }

    @Override
    public Movie getsMovieById(long id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    @Override
    public Movie getsMovieByTitle(String Title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(Title)) {
                return movie;
            }
        }
        return null;
    }

    @Override
    public void addMovie(Movie movie) {
        movie.setId(nextId++);
        movies.add(movie);
    }

    @Override
    public Movie deleteMovieById(long id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                movies.remove(movie);
                return movie;
            }
        }
        return null;
    }

    @Override
    public Movie deleteMovieByTitle(String title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                movies.remove(movie);
                return movie;
            }
        }
        return null;
    }

    @Override
    public Movie updateMovieById(long id, Movie updatedMovie) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                movie.setTitle(updatedMovie.getTitle());
                movie.setDescription(updatedMovie.getDescription());
                return movie;
            }
        }
        return null;
    }

    @Override
    public Movie updateMovieByTitle(String title, Movie updatedMovie) {
            for (Movie movie : movies) {
                if (movie.getTitle().equalsIgnoreCase(title)) {
                    movie.setTitle(updatedMovie.getTitle());
                    movie.setDescription(updatedMovie.getDescription());
                    return movie;
                }
            }
            return null;
    }
}
