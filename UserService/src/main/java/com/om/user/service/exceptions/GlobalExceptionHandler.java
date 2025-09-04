package com.om.user.service.exceptions;


import com.om.user.service.dtos.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundCustomException.class)
    public ResponseEntity<ApiResponse> userNotFoundCustomException(UserNotFoundCustomException e){


        ApiResponse build = ApiResponse.builder().msg(e.getMessage()).status(HttpStatus.NOT_FOUND).success(true).build();
        return new ResponseEntity<>(build,HttpStatus.NOT_FOUND);
    }
}
