package ru.vedismm.sdk.helper;

import java.security.SecureRandom;
import java.util.HexFormat;

/** Cryptographic idempotency-key helpers. */
public final class Idempotency {
    private static final SecureRandom RANDOM = new SecureRandom();

    private Idempotency() {}

    public static String newKey() {
        byte[] bytes = new byte[16];
        RANDOM.nextBytes(bytes);
        return fromBytes(bytes);
    }

    static String fromBytes(byte[] source) {
        if (source.length != 16) {
            throw new IllegalArgumentException("UUID source must contain exactly 16 bytes");
        }
        byte[] bytes = source.clone();
        bytes[6] = (byte) ((bytes[6] & 0x0f) | 0x40);
        bytes[8] = (byte) ((bytes[8] & 0x3f) | 0x80);
        String hex = HexFormat.of().formatHex(bytes);
        return hex.substring(0, 8)
                + '-'
                + hex.substring(8, 12)
                + '-'
                + hex.substring(12, 16)
                + '-'
                + hex.substring(16, 20)
                + '-'
                + hex.substring(20);
    }
}
