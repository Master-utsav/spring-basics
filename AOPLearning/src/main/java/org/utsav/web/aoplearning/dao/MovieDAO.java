package org.utsav.web.aoplearning.dao;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.utsav.web.aoplearning.entity.Movie;
import org.utsav.web.aoplearning.repository.IMovieRepository;

import java.util.Iterator;

public class MovieDAO implements IMovieDAO{

    @Autowired
    private IMovieRepository movieRepository;

    public Iterator<Movie> getAllMovies() {
        return movieRepository.findAll().iterator();
    }

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public Movie updateMovie(int id, Movie movie) throws EntityNotFoundException {
        Movie existing = movieRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Movie not found with id: " + id));

        if (movie.getMovieName() != null) {
            existing.setMovieName(movie.getMovieName());
        }
        if (movie.getTitle() != null) {
            existing.setTitle(movie.getTitle());
        }
        if (movie.getDescription() != null) {
            existing.setDescription(movie.getDescription());
        }
        if (movie.getGenre() != null && !movie.getGenre().isEmpty()) {
            existing.setGenre(movie.getGenre());
        }
        if (movie.getImageUrl() != null) {
            existing.setImageUrl(movie.getImageUrl());
        }
        if (movie.getReleasedDate() != null) {
            existing.setReleasedDate(movie.getReleasedDate());
        }
        if (movie.getRating() != null) {
            existing.setRating(movie.getRating());
        }

        return movieRepository.save(existing);
    }

    public void deleteMovie(int id) throws EntityNotFoundException {
        if (!movieRepository.existsById(id)) {
            throw new EntityNotFoundException("Movie not found with id: " + id);
        }
        movieRepository.deleteById(id);
    }
}
