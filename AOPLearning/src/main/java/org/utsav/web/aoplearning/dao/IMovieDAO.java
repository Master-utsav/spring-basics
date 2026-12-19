package org.utsav.web.aoplearning.dao;

import org.utsav.web.aoplearning.entity.Movie;

import java.util.Iterator;

public interface IMovieDAO {

    Iterator<Movie> getAllMovies();
    Iterator<Movie> getMoviePage(int page, int size);
    void addMovie(Movie movie);
    void updateMovie(int id, Movie movie);
    void deleteMovie(int id);
}
