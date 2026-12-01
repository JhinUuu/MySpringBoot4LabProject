package com.inspirecamp7.myspringboot4lab.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DefaultExceptionAdvice {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorObject> handleBusinessException(BusinessException exception) {
        ErrorObject error = new ErrorObject(
                exception.getStatus().value(), exception.getMessage());
        return ResponseEntity.status(exception.getStatus()).body(error);
    }
}
