package ru.vedismm.sdk.error;

/** Reports invalid client or call configuration before network I/O. */
public final class ConfigurationException extends VediSMMException {
    private static final long serialVersionUID = 1L;

    public ConfigurationException(String message) {
        super(message);
    }

    public ConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}
