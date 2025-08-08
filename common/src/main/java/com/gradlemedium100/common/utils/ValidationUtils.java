package com.gradlemedium100.common.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;

import com.gradlemedium100.common.exception.ValidationException;

/**
 * Utility class for validating objects against bean validation constraints.
 * This class provides helper methods for validating objects and generating validation error messages.
 */
public final class ValidationUtils {

    // Private constructor to prevent instantiation
    private ValidationUtils() {
        // Utility class should not be instantiated
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Static validator instance used for bean validation.
     * Initialized once during class loading to avoid repeated factory creation.
     */
    private static final jakarta.validation.Validator VALIDATOR;

    // Static initializer to create the validator instance
    static {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        VALIDATOR = factory.getValidator();
    }

    /**
     * Validates an object against bean validation constraints and throws an exception if validation fails.
     *
     * @param bean The bean to validate
     * @param <T> The type of bean
     * @throws ValidationException if the bean fails validation
     */
    public static <T> void validateBean(T bean) throws ValidationException {
        validateBean(bean, "Validation failed");
    }

    /**
     * Validates an object against bean validation constraints with custom message and throws an exception if validation fails.
     *
     * @param bean The bean to validate
     * @param message The base error message to use in the exception
     * @param <T> The type of bean
     * @throws ValidationException if the bean fails validation
     */
    public static <T> void validateBean(T bean, String message) throws ValidationException {
        if (bean == null) {
            throw new ValidationException("Bean cannot be null");
        }

        Set<ConstraintViolation<T>> violations = validateBeanConstraints(bean);
        
        if (!violations.isEmpty()) {
            List<String> errorMessages = new ArrayList<>();
            
            for (ConstraintViolation<T> violation : violations) {
                errorMessages.add(String.format(
                    "%s: %s (value: '%s')",
                    violation.getPropertyPath(),
                    violation.getMessage(),
                    violation.getInvalidValue() == null ? "null" : violation.getInvalidValue().toString()
                ));
            }
            
            throw new ValidationException(message, errorMessages);
        }
    }

    /**
     * Validates an object against bean validation constraints and returns the violations.
     *
     * @param bean The bean to validate
     * @param <T> The type of bean
     * @return A set of constraint violations, or an empty set if validation passes
     */
    public static <T> Set<ConstraintViolation<T>> validateBeanConstraints(T bean) {
        return VALIDATOR.validate(bean);
    }

    /**
     * Checks if a bean is valid according to its bean validation constraints.
     *
     * @param bean The bean to validate
     * @param <T> The type of bean
     * @return true if the bean is valid, false otherwise
     */
    public static <T> boolean isValid(T bean) {
        if (bean == null) {
            return false;
        }
        
        Set<ConstraintViolation<T>> violations = validateBeanConstraints(bean);
        return violations.isEmpty();
    }

    /**
     * Generates a formatted list of validation error messages for a bean.
     *
     * @param bean The bean to validate
     * @param <T> The type of bean
     * @return A list of validation error messages, or an empty list if validation passes
     */
    public static <T> List<String> getValidationErrors(T bean) {
        List<String> errors = new ArrayList<>();
        
        if (bean == null) {
            errors.add("Bean cannot be null");
            return errors;
        }
        
        for (ConstraintViolation<T> violation : validateBeanConstraints(bean)) {
            errors.add(String.format(
                "%s: %s (value: '%s')",
                violation.getPropertyPath(),
                violation.getMessage(),
                violation.getInvalidValue() == null ? "null" : violation.getInvalidValue().toString()
            ));
        }
        
        return errors;
    }
}