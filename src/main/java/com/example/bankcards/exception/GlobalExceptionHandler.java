package com.example.bankcards.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        return new ErrorResponse("NOT_FOUND", ex.getMessage(), request.getRequestURI());
    }

    @ExceptionHandler(NameAlreadyTakenException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleNameAlreadyTakenException(NameAlreadyTakenException ex, HttpServletRequest request) {
        return new ErrorResponse("CONFLICT", ex.getMessage(), request.getRequestURI());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ErrorResponse handleNotEnoughMoneyException(NotEnoughMoneyException ex, HttpServletRequest request) {
        return new ErrorResponse("UNPROCESSABLE_CONTENT", ex.getMessage(), request.getRequestURI());
    }


    @ExceptionHandler
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse handleIllegalAccessException(IllegalAccessException ex, HttpServletRequest request) {
        return new ErrorResponse("FORBIDDEN", "Access denied: " + ex.getMessage(), request.getRequestURI());
    }

//    @ExceptionHandler(Exception.class)
//    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//    public ErrorResponse handleAllUncaught(Exception ex, HttpServletRequest request) {
//        return new ErrorResponse("INTERNAL_ERROR", "An unexpected error occurred", request.getRequestURI());
//    }
}
