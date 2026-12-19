package org.utsav.web.aoplearning.service;

import org.utsav.web.aoplearning.dto.MovieDTO;

import java.util.Iterator;

public interface IMovieService {
     Iterator<MovieDTO> getAllMovies();
     Iterator<MovieDTO> getMoviePage(int pageNumber, int size);
     void addMovie(MovieDTO movieDTO);
     void updateMovie(int id, MovieDTO movieDTO);
     void deleteMovie(int id);
}
