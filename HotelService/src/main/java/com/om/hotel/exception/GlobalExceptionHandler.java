package com.om.hotel.exception;

import com.om.hotel.dtos.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HotelNotFoundException.class)
    public ResponseEntity<ApiResponse> hotelNotFoundException(HotelNotFoundException e){

        ApiResponse build = ApiResponse.builder().msg(e.getMessage()).status(HttpStatus.NOT_FOUND).success(true).build();
         return new ResponseEntity<>(build,HttpStatus.NOT_FOUND);
    }
}
