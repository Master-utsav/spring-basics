package org.utsav.web.aoplearning.service;

import org.utsav.web.aoplearning.dto.MovieDTO;

import java.util.Iterator;

public interface IMovieService {
     Iterator<MovieDTO> getAllMovies();
     boolean addMovie(MovieDTO movieDTO);
     boolean updateMovie(int id, MovieDTO movieDTO);
     boolean deleteMovie(int id);
}
