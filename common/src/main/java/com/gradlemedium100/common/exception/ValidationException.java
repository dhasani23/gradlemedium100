package com.gradlemedium100.common.exception;

import java.util.ArrayList;
import java.util.List;

/**
 * Exception thrown when validation of data fails.
 */
public class ValidationException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    
    /**
     * List of validation error messages
     */
    private List<String> errorMessages = new ArrayList<>();

    /**
     * Constructs a new ValidationException with the specified message.
     *
     * @param message the validation error message
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Constructs a new ValidationException with the specified message and cause.
     *
     * @param message the validation error message
     * @param cause the cause of the validation failure
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new ValidationException with the specified cause.
     *
     * @param cause the cause of the validation failure
     */
    public ValidationException(Throwable cause) {
        super(cause);
    }
    
    /**
     * Constructs a new ValidationException with the specified message and error messages.
     *
     * @param message the validation error message
     * @param errorMessages a list of specific validation error messages
     */
    public ValidationException(String message, List<String> errorMessages) {
        super(message);
        if (errorMessages != null) {
            this.errorMessages.addAll(errorMessages);
        }
    }
    
    /**
     * Gets the list of validation error messages.
     *
     * @return the list of validation error messages
     */
    public List<String> getErrorMessages() {
        return errorMessages;
    }
    
    /**
     * Adds an error message to the list of validation error messages.
     *
     * @param errorMessage the error message to add
     */
    public void addErrorMessage(String errorMessage) {
        this.errorMessages.add(errorMessage);
    }
    
    /**
     * Checks if this exception contains specific error messages.
     *
     * @return true if this exception contains error messages, false otherwise
     */
    public boolean hasErrorMessages() {
        return !errorMessages.isEmpty();
    }
}