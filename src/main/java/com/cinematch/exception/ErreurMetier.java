package com.cinematch.exception;

/**
 * Exception raised when a CineMatch business rule is not respected.
 */
public class ErreurMetier extends RuntimeException {
    public ErreurMetier(String message) {
        super(message);
    }
}
