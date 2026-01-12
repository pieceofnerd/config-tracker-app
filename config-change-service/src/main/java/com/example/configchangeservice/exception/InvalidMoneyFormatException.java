package com.example.configchangeservice.exception;

public class InvalidMoneyFormatException extends RuntimeException {

    public InvalidMoneyFormatException(String message) {
        super(message);
    }

    public InvalidMoneyFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}