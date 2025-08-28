package com.zosh.dtos.bases;

import java.time.LocalDateTime;

public class BaseResponse<T> {
    private boolean isSuccess;
    private String message;
    private T data;
    private LocalDateTime responsDateTime;

    public BaseResponse() {
        this.responsDateTime = LocalDateTime.now();
    }

    public BaseResponse(boolean isSuccess, String message, T data) {
        this.isSuccess = isSuccess;
        this.message = message;
        this.data = data;
        this.responsDateTime = LocalDateTime.now();
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean isSuccess) {
        this.isSuccess = isSuccess;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public LocalDateTime getResponsDateTime() {
        return responsDateTime;
    }

    public void setResponsDateTime(LocalDateTime responsDateTime) {
        this.responsDateTime = responsDateTime;
    }
}
