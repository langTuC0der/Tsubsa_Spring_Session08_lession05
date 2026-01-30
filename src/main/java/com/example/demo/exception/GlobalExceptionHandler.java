package com.example.demo.exception;


import com.example.demo.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Bắt lỗi File quá lớn (Dựa trên config trong application.properties)
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ErrorResponse> handleMaxSizeException(MaxUploadSizeExceededException exc) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.EXPECTATION_FAILED.value(), // 417 hoặc dùng 413 Payload Too Large
                "File quá lớn! Vui lòng chỉ tải lên file dưới 2MB.",
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(error);
    }

    // 2. Bắt các lỗi Runtime khác (Ví dụ: Lỗi validate định dạng ảnh)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException exc) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                exc.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    // 3. Bắt tất cả các lỗi còn lại (Lỗi hệ thống)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception exc) {
        // Log lỗi ra console để Dev xem
        exc.printStackTrace();

        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(), // 500
                "Lỗi hệ thống, vui lòng thử lại sau.",
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
