package org.utsav.web.aoplearning.dao;

import org.utsav.web.aoplearning.entity.Movie;

import java.util.Iterator;

public interface IMovieDAO {

    Iterator<Movie> getAllMovies();
    Movie addMovie(Movie movie);
    Movie updateMovie(int id, Movie movie);
    void deleteMovie(int id);
}
