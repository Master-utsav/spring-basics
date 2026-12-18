package org.utsav.web.aoplearning.repository;

import org.springframework.data.repository.CrudRepository;
import org.utsav.web.aoplearning.entity.Movie;

public interface IMovieRepository extends CrudRepository<Movie, Integer> {
}
