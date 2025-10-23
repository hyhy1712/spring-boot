package com.example.demo.ulti;

import com.example.demo.dto.response.ApiResponse;
import com.example.demo.enums.ResponseCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;

import java.util.Map;

public class ResponseUltis {
    public static <T> ResponseEntity<ApiResponse<T>> success(String message, @Nullable T data) {
        ApiResponse<T> response = new ApiResponse<>(
                ResponseCode.SUCCESS.getCode(),
                message,
                data
        );
        return ResponseEntity.ok(response);
    }

    public static <T> ResponseEntity<ApiResponse<T>> success(@Nullable T data) {
        return success(ResponseCode.SUCCESS.getMessage(), data);
    }

    public static <T> ResponseEntity<ApiResponse<T>> fail(String message) {
        ApiResponse<T> response = new ApiResponse<>(
                ResponseCode.FAIL.getCode(),
                message
        );
        return ResponseEntity.badRequest().body(response);
    }

    public static <T> ResponseEntity<ApiResponse<T>> fail() {
        return fail(ResponseCode.FAIL.getMessage());
    }

    public static <T> ResponseEntity<ApiResponse<T>> notFound() {
        ApiResponse<T> response = new ApiResponse<>(
                ResponseCode.NOT_FOUND.getCode(),
                ResponseCode.NOT_FOUND.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    public static <T> ResponseEntity<ApiResponse<T>> badRequest(T data) {
        ApiResponse<T> response = new ApiResponse<>(
                ResponseCode.BAD_REQUEST.getCode(),
                ResponseCode.BAD_REQUEST.getMessage(),
                data
        );
        return ResponseEntity.badRequest().body(response);
    }

    public static <T> ResponseEntity<ApiResponse<T>> exception(String message) {
        ApiResponse<T> response = new ApiResponse<>(
                ResponseCode.EXCEPTION.getCode(),
                message
        );
        return ResponseEntity.internalServerError().body(response);
    }
}
