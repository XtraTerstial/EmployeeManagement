package com.employeeManagement.AboutLayersInSpringBoot.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;

public class ApiResponse<T> { //<T> is a generic type parameter that allows the class to handle any type of data

    @JsonFormat(pattern = "hh:mm:ss dd-MM-yyyy") // Use 'MM' for month, 'dd' for day
    // The pattern is corrected to use 'MM' for month and 'dd' for day
    private LocalDateTime timeStramp;
    private T data;
    private ApiError error;

    public ApiResponse() {
        this.timeStramp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this();
        this.data = data;
    }

    public ApiResponse(ApiError error) {
        this();
        this.error = error;
    }


}
