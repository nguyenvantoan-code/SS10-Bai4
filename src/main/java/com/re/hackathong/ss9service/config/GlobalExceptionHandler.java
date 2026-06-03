package com.re.hackathong.ss9service.config;

import com.re.hackathong.ss9service.dto.ErrorResponse;
import com.re.hackathong.ss9service.exception.PromotionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Global Exception Handler
 * Bắt và xử lý tất cả các ngoại lệ trong ứng dụng
 * Trả về JSON định dạng thống nhất
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Xử lý ngoại lệ nghiệp vụ: PromotionException
     * HTTP 400 Bad Request + Log WARN
     */
    @ExceptionHandler(PromotionException.class)
    public ResponseEntity<ErrorResponse> handlePromotionException(
            PromotionException ex,
            WebRequest request
    ) {
        log.warn("[Business Error] PromotionException: {} | errorCode: {} | path: {}",
            ex.getMessage(), ex.getErrorCode(), request.getDescription(false));

        ErrorResponse errorResponse = ErrorResponse.builder()
            .status(HttpStatus.BAD_REQUEST.value())
            .errorCode(ex.getErrorCode())
            .message(ex.getMessage())
            .timestamp(LocalDateTime.now().format(formatter))
            .path(request.getDescription(false).replace("uri=", ""))
            .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Xử lý validation errors
     * HTTP 400 Bad Request + Log WARN
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            WebRequest request
    ) {
        StringBuilder errors = new StringBuilder();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.append(fieldName).append(": ").append(errorMessage).append("; ");
        });

        log.warn("[Validation Error] Input validation failed: {} | path: {}",
            errors, request.getDescription(false));

        ErrorResponse errorResponse = ErrorResponse.builder()
            .status(HttpStatus.BAD_REQUEST.value())
            .errorCode("VALIDATION_ERROR")
            .message(errors.toString())
            .timestamp(LocalDateTime.now().format(formatter))
            .path(request.getDescription(false).replace("uri=", ""))
            .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Xử lý lỗi hệ thống chung
     * HTTP 500 Internal Server Error + Log ERROR (không xuất stack trace cho client)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            WebRequest request
    ) {
        log.error("[System Error] Unhandled exception: {} | Exception Type: {} | path: {}",
            ex.getMessage(), ex.getClass().getSimpleName(), request.getDescription(false), ex);

        ErrorResponse errorResponse = ErrorResponse.builder()
            .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
            .message("Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên")
            .timestamp(LocalDateTime.now().format(formatter))
            .path(request.getDescription(false).replace("uri=", ""))
            .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}

