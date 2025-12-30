package com.titanium.common;

import org.slf4j.LoggerFactory;

/**
 * Logging utility for the Titanium Engine
 * Provides a simple logging interface with SLF4J backend
 */
public final class Logger {

    private final org.slf4j.Logger logger;

    /**
     * Create a logger for the given class
     *
     * @param clazz the class to create the logger for
     * @return a new Logger instance
     */
    public static Logger getLogger(Class<?> clazz) {
        return new Logger(LoggerFactory.getLogger(clazz));
    }

    /**
     * Create a logger with the given name
     *
     * @param name the name of the logger
     * @return a new Logger instance
     */
    public static Logger getLogger(String name) {
        return new Logger(LoggerFactory.getLogger(name));
    }

    private Logger(org.slf4j.Logger logger) {
        this.logger = logger;
    }

    /**
     * Log a message at TRACE level
     */
    public void trace(String message) {
        logger.trace(message);
    }

    /**
     * Log a formatted message at TRACE level
     */
    public void trace(String format, Object... args) {
        logger.trace(String.format(format, args));
    }

    /**
     * Log a message at DEBUG level
     */
    public void debug(String message) {
        logger.debug(message);
    }

    /**
     * Log a formatted message at DEBUG level
     */
    public void debug(String format, Object... args) {
        logger.debug(String.format(format, args));
    }

    /**
     * Log a message at INFO level
     */
    public void info(String message) {
        logger.info(message);
    }

    /**
     * Log a formatted message at INFO level
     */
    public void info(String format, Object... args) {
        logger.info(String.format(format, args));
    }

    /**
     * Log a message at WARN level
     */
    public void warn(String message) {
        logger.warn(message);
    }

    /**
     * Log a formatted message at WARN level
     */
    public void warn(String format, Object... args) {
        logger.warn(String.format(format, args));
    }

    /**
     * Log a warning with an exception
     */
    public void warn(String message, Throwable throwable) {
        logger.warn(message, throwable);
    }

    /**
     * Log a message at ERROR level
     */
    public void error(String message) {
        logger.error(message);
    }

    /**
     * Log a formatted message at ERROR level
     */
    public void error(String format, Object... args) {
        logger.error(String.format(format, args));
    }

    /**
     * Log an error with an exception
     */
    public void error(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    /**
     * Log an exception
     */
    public void error(Throwable throwable) {
        logger.error(throwable.getMessage(), throwable);
    }

    /**
     * Check if TRACE level is enabled
     */
    public boolean isTraceEnabled() {
        return logger.isTraceEnabled();
    }

    /**
     * Check if DEBUG level is enabled
     */
    public boolean isDebugEnabled() {
        return logger.isDebugEnabled();
    }

    /**
     * Check if INFO level is enabled
     */
    public boolean isInfoEnabled() {
        return logger.isInfoEnabled();
    }

    /**
     * Check if WARN level is enabled
     */
    public boolean isWarnEnabled() {
        return logger.isWarnEnabled();
    }

    /**
     * Check if ERROR level is enabled
     */
    public boolean isErrorEnabled() {
        return logger.isErrorEnabled();
    }
}
