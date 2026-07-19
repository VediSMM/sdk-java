package ru.vedismm.sdk.webhook;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import ru.vedismm.sdk.error.ConfigurationException;

/** Constant-time HMAC-SHA256 webhook signature verifier. */
public final class WebhookVerifier {
    private static final Duration DEFAULT_TOLERANCE = Duration.ofMinutes(5);

    private WebhookVerifier() {}

    public static boolean verify(WebhookVerification verification) {
        java.util.Objects.requireNonNull(verification, "verification");
        if (verification.secret() == null || verification.secret().isBlank()) {
            throw new ConfigurationException("webhook secret must not be blank");
        }
        Duration tolerance = verification.tolerance() == null ? DEFAULT_TOLERANCE : verification.tolerance();
        if (tolerance.isNegative()) {
            throw new ConfigurationException("webhook tolerance must not be negative");
        }
        if (verification.timestamp() == null || !verification.timestamp().matches("[0-9]{10,19}")) {
            return false;
        }
        long epochSeconds;
        try {
            epochSeconds = Long.parseLong(verification.timestamp());
        } catch (NumberFormatException invalid) {
            return false;
        }
        Instant now = verification.now() == null ? Instant.now() : verification.now();
        Duration age =
                Duration.between(Instant.ofEpochSecond(epochSeconds), now).abs();
        if (age.compareTo(tolerance) > 0) {
            return false;
        }
        byte[] provided = parseSignature(verification.signature());
        if (provided.length == 0) {
            return false;
        }
        byte[] expected = digest(verification.secret(), verification.timestamp(), verification.body());
        if (!MessageDigest.isEqual(expected, provided)) {
            return false;
        }
        boolean replayRequested = verification.eventId() != null || verification.replayStore() != null;
        if (!replayRequested) {
            return true;
        }
        if (verification.eventId() == null || verification.eventId().isBlank() || verification.replayStore() == null) {
            throw new ConfigurationException("event ID and replay store must be provided together");
        }
        return verification.replayStore().claim(verification.eventId(), now.plus(tolerance));
    }

    private static byte[] parseSignature(String value) {
        if (value == null || !value.matches("v1=[0-9a-fA-F]{64}")) {
            return new byte[0];
        }
        return HexFormat.of().parseHex(value.substring(3));
    }

    private static byte[] digest(String secret, String timestamp, byte[] body) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            mac.update(timestamp.getBytes(StandardCharsets.US_ASCII));
            mac.update((byte) '.');
            return mac.doFinal(body);
        } catch (GeneralSecurityException unavailable) {
            throw new IllegalStateException("HmacSHA256 is unavailable", unavailable);
        }
    }
}
