package org.schildawg.utils;

/**
 * Utility to validate parameters!
 */
public final class Validate {
    /**
     * Validate that the specified argument is not null;otherwise throwing an exception with the specified message.
     * @param parameter the parameter to validate.
     * @param message message included in Exception.
     * @throws NullPointerException if parameter is null.
     */
    public static void notNull(Object parameter, String message) {
        if (parameter == null) {
            throw new NullPointerException(message);
        }
    }
}
