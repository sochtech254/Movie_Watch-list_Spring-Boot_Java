package com.sochtech.movie_watch_list.movie.repository;

import com.sochtech.movie_watch_list.movie.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Movie findByTitle(String title);
    void deleteByTitle(String title);
}
