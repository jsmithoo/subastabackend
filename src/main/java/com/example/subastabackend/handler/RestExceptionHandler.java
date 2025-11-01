package com.example.subastabackend.handler;
import com.example.subastabackend.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import javax.servlet.http.HttpServletRequest;
import java.nio.file.AccessDeniedException;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler({NotFoundException.class, FileNotFoundException.class})
    public ResponseEntity<ExceptionResponse> handlerNotFoundException (Exception exception, HttpServletRequest request){
        ExceptionResponse exceptionResponse = new ExceptionResponse(request.getRequestURI(), exception.getMessage());
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnauthorizationException.class)
    public ResponseEntity<ExceptionResponse> handlerUnauthorizationException (UnauthorizationException exception, HttpServletRequest request){
        ExceptionResponse exceptionResponse = new ExceptionResponse(request.getRequestURI(), exception.getMessage());
        return new ResponseEntity<>(exceptionResponse, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler({MandatoryParameterException.class, ConflictException.class})
    public ResponseEntity<ExceptionResponse> handlerMandatoryParameterException(RuntimeException exception, HttpServletRequest request){
        ExceptionResponse exceptionResponse = new ExceptionResponse(request.getRequestURI(), exception.getMessage());
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionResponse> handlerSpringSecurityDenied (final AccessDeniedException e, HttpServletRequest request){
        ExceptionResponse error = new ExceptionResponse();
        error.setErrorMessage(e.getMessage());
        error.setUrl(request.getRequestURI());
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handlerConnectionException(Exception exception, HttpServletRequest request) {
        ExceptionResponse exceptionResponse = new ExceptionResponse(request.getRequestURI(), exception.getMessage());
        return new ResponseEntity<>(exceptionResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
