package com.rsj.cloud.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class BusinessLogicException extends RuntimeException {
    public BusinessLogicException(String message) {
        super(message);
    }
}
