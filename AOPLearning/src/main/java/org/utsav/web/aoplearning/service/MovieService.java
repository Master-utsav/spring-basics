package org.utsav.web.aoplearning.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.utsav.web.aoplearning.dao.IMovieDAO;
import org.utsav.web.aoplearning.dto.MovieDTO;
import org.utsav.web.aoplearning.entity.Movie;

import java.util.ArrayList;
import java.util.Iterator;

public class MovieService implements IMovieService {

    @Autowired
    IMovieDAO movieDAO;

    @Override
    public Iterator<MovieDTO> getAllMovies() {
        Iterator<Movie> movies = movieDAO.getAllMovies();
        ArrayList<MovieDTO> movieDTO = new ArrayList<>();
        BeanUtils.copyProperties(movies, movieDTO);
        return movieDTO.iterator();
    }

    @Override
    public boolean addMovie(MovieDTO movieDTO) {
        Movie movie = new Movie();
        BeanUtils.copyProperties(movieDTO, movie);
        movie = movieDAO.addMovie(movie);
        return movie != null;
    }

    @Override
    public boolean updateMovie(int id, MovieDTO movieDTO) {
        Movie movie = new Movie();
        BeanUtils.copyProperties(movieDTO, movie);
        try{
            movieDAO.updateMovie(id, movie);
            return true;
        }
        catch (EntityNotFoundException e){
            return false;
        }
    }

    @Override
    public boolean deleteMovie(int id) {
        try{
            movieDAO.deleteMovie(id);
            return true;
        }
        catch (EntityNotFoundException e){
            return false;
        }
    }
}
