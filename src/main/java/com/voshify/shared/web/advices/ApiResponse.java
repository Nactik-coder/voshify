package com.voshify.shared.web.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ApiResponse<T>{
    @JsonFormat(pattern = "ss:mm:hh dd-MM-yyyy")
    LocalDateTime timestamp;
    ApiError apiError;
    T body;
    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }
    public ApiResponse(ApiError apiError) {
        this();
        this.apiError = apiError;
    }
    public ApiResponse(T body) {
        this();
        this.body = body;
    }
}
