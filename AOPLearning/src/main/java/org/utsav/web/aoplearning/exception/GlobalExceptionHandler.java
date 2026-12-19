package org.utsav.web.aoplearning.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.utsav.web.aoplearning.dto.ApiResponse;
import org.utsav.web.aoplearning.enums.ResponseType;
import org.utsav.web.aoplearning.exception.auth.AuthException;
import org.utsav.web.aoplearning.exception.auth.UserAlreadyExistsException;
import org.utsav.web.aoplearning.exception.auth.UserNotFoundException;
import org.utsav.web.aoplearning.exception.movie.MovieAlreadyExistsException;
import org.utsav.web.aoplearning.exception.movie.MovieException;
import org.utsav.web.aoplearning.exception.movie.MovieNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Movie Exception
    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> movieNotFoundRuntimeExceptionHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> movieAlreadyExistsRuntimeExceptionHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(MovieException.class)
    public ResponseEntity<ApiResponse<Void>> movieRuntimeExceptionHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    // Auth Exception
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> userNotFoundRuntimeExceptionHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> userAlreadyExistsRuntimeExceptionHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(AuthException.class)
    public ResponseEntity<ApiResponse<Void>> authRuntimeExceptionHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

}
