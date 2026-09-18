package com.voshify.shared.web.advices;

import com.voshify.administration.Exceptions.ResourceNotFoundException;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExeptionsHandler {
    Logger logger = org.slf4j.LoggerFactory.getLogger(GlobalExeptionsHandler.class);
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFoundException(ResourceNotFoundException exception){
        ApiError apiError = ApiError
                .builder()
                .message("Resource not found exception")
                .status(HttpStatus.NOT_FOUND)
                .subErrorsMassage(List.of(exception.getMessage()))
                .build();
        logger.warn("Resource not found: {}",  exception.getMessage());
        return new ResponseEntity<>(new ApiResponse(apiError), apiError.getStatus());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleInputValidationException(MethodArgumentNotValidException exception){
        ApiError apiError = ApiError.
                builder()
                .message("Input validation failed exception")
                .status(HttpStatus.BAD_REQUEST)
                .subErrorsMassage(exception
                        .getBindingResult()
                        .getAllErrors()
                        .stream()
                        .map(error -> error.getDefaultMessage())
                        .toList())
                .build();
        logger.warn("Input validation failed: " + exception.getMessage());
        return new ResponseEntity<>(new ApiResponse(apiError), apiError.getStatus());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception exception){
        ApiError apiError = ApiError
                .builder()
                .message("exception")
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .subErrorsMassage(List.of(exception.getMessage()))
                .build();
        logger.error("exception: " + exception.getMessage());
        return new ResponseEntity<>(new ApiResponse(apiError), apiError.getStatus());
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<?>> handleInvalidInputException(IllegalArgumentException exception){
        ApiError apiError =ApiError
                .builder()
                .message("Input Invalid exception")
                .status(HttpStatus.BAD_REQUEST)
                .subErrorsMassage(List.of(exception.getMessage()))
                .build();
        logger.warn("Input Invalid exception: " + exception.getMessage());
        return new ResponseEntity<>(new ApiResponse(apiError), apiError.getStatus());
    }
}
