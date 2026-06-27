package com.example.appointmentservice.exception;

import com.example.appointmentservice.dto.ApiResponseError;
import com.example.appointmentservice.dto.RateLimitErrorResponse;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Xử lý Rate Limiter Exception
    @ExceptionHandler(RequestNotPermitted.class)
    public ResponseEntity<RateLimitErrorResponse> handleRequestNotPermitted(RequestNotPermitted e) {
        log.warn("Rate limit exceeded: {}", e.getMessage());

        RateLimitErrorResponse error = new RateLimitErrorResponse(
                "Bạn đã gửi quá 5 request mỗi 10 giây",
                "Error",
                HttpStatus.TOO_MANY_REQUESTS.value()
        );
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(error);
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ApiResponseError> handleResourceAccessException(ResourceAccessException e) {
        log.error("Connection error to Service: {}", e.getMessage());

        ApiResponseError error = new ApiResponseError(
                "Hiện tại không thể kết nối đến dịch vụ, vui lòng thử lại sau vài giây",
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                "Service Connection Error"
        );
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleGenericException(Exception e) {
        log.error("Unexpected error: {}", e.getMessage(), e);

        ApiResponseError error = new ApiResponseError(
                "An unexpected error occurred",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}