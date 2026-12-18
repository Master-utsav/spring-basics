package org.utsav.web.aoplearning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.utsav.web.aoplearning.dto.ApiResponse;
import org.utsav.web.aoplearning.dto.MovieDTO;
import org.utsav.web.aoplearning.enums.ResponseType;
import org.utsav.web.aoplearning.service.IMovieService;

import java.util.Iterator;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    private IMovieService movieService;

    @GetMapping
    public ResponseEntity<ApiResponse<Iterator<MovieDTO>>> moviesGetMapper() {
        Iterator<MovieDTO> movies = movieService.getAllMovies();
        if(movies == null){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.ERROR, "Failed to fetched movies", null));
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(),  ResponseType.SUCCESS, "Movies fetched successfully", movies));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MovieDTO>> moviesPostMapper(@RequestBody MovieDTO movieDTO) {
        boolean isSuccess = movieService.addMovie(movieDTO);
        if(!isSuccess){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.ERROR, "Failed to add a movie", null));
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse<>(HttpStatus.CREATED.value(), ResponseType.SUCCESS, "Movie added successfully", movieDTO));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<MovieDTO>> moviesPatchMapper(
            @PathVariable int id,
            @RequestBody MovieDTO movieDTO) {

        boolean isSuccess = movieService.updateMovie(id, movieDTO);
        if(!isSuccess){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.ERROR, "Failed to update a movie", null));
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "Movie updated successfully", movieDTO));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> movieDeleteMapper(@PathVariable int id) {
        boolean isSuccess = movieService.deleteMovie(id);
        if(!isSuccess){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.ERROR, "Failed to delete a movie", null));
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "Movie deleted successfully", null));
    }
}
