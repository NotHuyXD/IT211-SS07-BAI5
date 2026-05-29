package com.bank.digital.transaction.exception;

import com.bank.digital.transaction.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            HighRiskException.class,
            InvalidAddressException.class,
            InvalidAmountException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<ApiError> handleBusinessException(RuntimeException ex) {
        ApiError error = new ApiError(
                400,
                "Bad Request",
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneralException(Exception ex) {
        ApiError error = new ApiError(
                400,
                "Bad Request",
                "Yêu cầu không hợp lệ hoặc hệ thống không thể xử lý.",
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}