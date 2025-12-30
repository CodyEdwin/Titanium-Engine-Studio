package com.titanium.common;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * Utility class for null safety and precondition checks
 */
public final class Preconditions {

    private Preconditions() {
        // Utility class - prevent instantiation
    }

    /**
     * Checks that the given value is not null
     *
     * @param value the value to check
     * @param message the exception message if the check fails
     * @return the value if not null
     * @throws NullPointerException if value is null
     */
    public static <T> T requireNotNull(T value, String message) {
        return Objects.requireNonNull(value, message);
    }

    /**
     * Checks that the given value is not null
     *
     * @param value the value to check
     * @return the value if not null
     * @throws NullPointerException if value is null
     */
    public static <T> T requireNotNull(T value) {
        return Objects.requireNonNull(value);
    }

    /**
     * Checks that the given value is not null, using a supplier for the message
     *
     * @param value the value to check
     * @param messageSupplier the supplier for the exception message
     * @return the value if not null
     * @throws NullPointerException if value is null
     */
    public static <T> T requireNotNull(T value, Supplier<String> messageSupplier) {
        return Objects.requireNonNull(value, messageSupplier);
    }

    /**
     * Checks that the given value is null
     *
     * @param value the value to check
     * @param message the exception message if the check fails
     * @throws IllegalArgumentException if value is not null
     */
    public static void requireNull(Object value, String message) {
        if (value != null) {
            throw new IllegalArgumentException(message);
        }
    }

    /**
     * Checks that the given boolean condition is true
     *
     * @param condition the condition to check
     * @param message the exception message if the check fails
     * @throws IllegalArgumentException if condition is false
     */
    public static void requireArgument(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }

    /**
     * Checks that the given boolean condition is true
     *
     * @param condition the condition to check
     * @param messageSupplier the supplier for the exception message
     * @throws IllegalArgumentException if condition is false
     */
    public static void requireArgument(boolean condition, Supplier<String> messageSupplier) {
        if (!condition) {
            throw new IllegalArgumentException(messageSupplier.get());
        }
    }

    /**
     * Checks that the given value is within the specified range
     *
     * @param value the value to check
     * @param min the minimum allowed value (inclusive)
     * @param max the maximum allowed value (inclusive)
     * @param message the exception message if the check fails
     * @return the value if within range
     * @throws IllegalArgumentException if value is out of range
     */
    public static float requireInRange(float value, float min, float max, String message) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

    /**
     * Checks that the given value is within the specified range
     *
     * @param value the value to check
     * @param min the minimum allowed value (inclusive)
     * @param max the maximum allowed value (inclusive)
     * @param message the exception message if the check fails
     * @return the value if within range
     * @throws IllegalArgumentException if value is out of range
     */
    public static int requireInRange(int value, int min, int max, String message) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

    /**
     * Returns the given value if not null, otherwise returns the default value
     *
     * @param value the value to check
     * @param defaultValue the default value to return if value is null
     * @return the value if not null, otherwise the default value
     */
    public static <T> T defaultIfNull(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * Returns the given value if not null, otherwise throws an exception
     *
     * @param value the value to check
     * @param exceptionSupplier the supplier for the exception to throw
     * @return the value if not null
     * @throws X the exception from the supplier if value is null
     */
    public static <T, X extends Throwable> T requireNotNullOrThrow(
            T value, Supplier<? extends X> exceptionSupplier) throws X {
        if (value == null) {
            throw exceptionSupplier.get();
        }
        return value;
    }
}
