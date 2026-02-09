package org.cic.ordermanagement.exception;

public class ValidationExceptions extends RuntimeException {
    public ValidationExceptions(String message)
    {
        super(message);
    }
}
