package com.example.b4_ss3.model.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ApiDataRespose<T> {
    private Boolean success;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
