package com.ntai18.common.exception;

import com.ntai18.features.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

@Slf4j
@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(ApartmentManagementException.class)
    public ResponseEntity<ApiResponse> handleException(ApartmentManagementException e){
        ErrorCode errorCode = e.getErrorCode();
        return ResponseEntity.ok().body(ApiResponse.errorException(errorCode.getCode(), errorCode.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleException(MethodArgumentNotValidException e) {
        return ResponseEntity.ok().body(ApiResponse.errorException(e.getStatusCode().value(), e.getBindingResult().getFieldError().getDefaultMessage()));
    }

    @ExceptionHandler(Exception.class) //500
    public ResponseEntity<ApiResponse> handleAllException(Exception e, HttpServletRequest request){
       return ResponseEntity.ok().body(ApiResponse.errorException(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage() + " --- path :" + request.getRequestURI()));
    }

    @ExceptionHandler({SQLException.class, DataAccessException.class}) //exception db
    public ResponseEntity<ApiResponse> handleDatabaseException(Exception e, HttpServletRequest request){
        return ResponseEntity.ok().body(ApiResponse.errorException(HttpStatus.CONFLICT.value(), e.getMessage() + " --- path :" + request.getRequestURI()));
    }



}
