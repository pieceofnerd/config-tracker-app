package com.example.configchangeservice.exception;

public class ConfigChangeNotFoundException extends RuntimeException {

    public ConfigChangeNotFoundException(String message) {
        super(message);
    }

    public ConfigChangeNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}