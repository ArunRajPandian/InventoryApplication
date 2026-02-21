package com.inventory.search.exception;

import java.util.List;

public class ApiError {
    private String message;
    private List<String> details;

    public ApiError(String message) {
        this.message = message;
    }

    public ApiError(String message, List<String> details) {
        this.message = message;
        this.details = details;
    }

    // getters and setters
}
