package com.ntai18.features;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiResponse<T> {
    private int code = 200;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(200, message, null);
    }
    public static <T> ApiResponse<T> successMess(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }

    public static <T> ApiResponse<T> successMessData(String message, T data) {
        return new ApiResponse<>(200, message, data);
    }
    public static <T> ApiResponse<T> successData(T data) {
        return new ApiResponse<>(200, null, data);
    }

    public static <T> ApiResponse<T> errorException(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }
}
