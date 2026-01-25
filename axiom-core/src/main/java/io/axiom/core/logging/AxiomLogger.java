package io.axiom.core.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Consistent logging wrapper for AXIOM.
 */
public class AxiomLogger {
    private final Logger logger;

    private AxiomLogger(Class<?> clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }

    public static AxiomLogger getLogger(Class<?> clazz) {
        return new AxiomLogger(clazz);
    }

    public void info(String message) {
        logger.info(message);
    }

    public void info(String format, Object... args) {
        logger.info(format, args);
    }

    public void warn(String message) {
        logger.warn(message);
    }

    public void warn(String format, Object... args) {
        logger.warn(format, args);
    }

    public void error(String message) {
        logger.error(message);
    }

    public void error(String format, Object... args) {
        logger.error(format, args);
    }

    public void error(String message, Throwable t) {
        logger.error(message, t);
    }

    public void debug(String message) {
        logger.debug(message);
    }

    public void debug(String format, Object... args) {
        logger.debug(format, args);
    }
}
