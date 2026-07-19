package ru.vedismm.sdk.model;

import java.io.IOException;
import java.io.InputStream;

/** Opens one fresh request stream for every transport attempt. */
@FunctionalInterface
public interface InputStreamSupplier {
    InputStream open() throws IOException;
}
