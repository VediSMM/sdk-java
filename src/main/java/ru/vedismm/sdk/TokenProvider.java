package ru.vedismm.sdk;

/** Resolves an in-memory access token immediately before an authenticated call. */
@FunctionalInterface
public interface TokenProvider {
    String resolve() throws Exception;
}
