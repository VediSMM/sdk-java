package ru.vedismm.sdk.helper;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import ru.vedismm.sdk.error.CancelledException;
import ru.vedismm.sdk.error.PaginationException;

/** Lazy pull-based opaque cursor pager with loop detection. */
public final class Pager<T> {
    private final PageFetcher<T> fetcher;
    private final CancellationToken cancellationToken;
    private final Set<String> seen = new HashSet<>();
    private Iterator<T> current = java.util.Collections.emptyIterator();
    private String cursor;
    private boolean exhausted;

    public Pager(PageFetcher<T> fetcher) {
        this(fetcher, null, CancellationToken.NONE);
    }

    public Pager(PageFetcher<T> fetcher, String initialCursor) {
        this(fetcher, initialCursor, CancellationToken.NONE);
    }

    public Pager(PageFetcher<T> fetcher, String initialCursor, CancellationToken cancellationToken) {
        this.fetcher = java.util.Objects.requireNonNull(fetcher, "fetcher");
        this.cancellationToken = java.util.Objects.requireNonNull(cancellationToken, "cancellation token");
        this.cursor = initialCursor;
        if (initialCursor != null) {
            if (initialCursor.isBlank()) {
                throw new IllegalArgumentException("initial cursor must be null or non-blank");
            }
            seen.add(initialCursor);
        }
    }

    public synchronized Optional<T> next() {
        while (true) {
            checkCancellation();
            if (current.hasNext()) {
                return Optional.ofNullable(current.next());
            }
            if (exhausted) {
                return Optional.empty();
            }
            Page<T> page = java.util.Objects.requireNonNull(fetcher.fetch(cursor), "fetched page");
            String next = page.nextCursor();
            if (next != null && !seen.add(next)) {
                throw new PaginationException("VediSMM pagination cursor loop detected");
            }
            current = page.data().iterator();
            cursor = next;
            exhausted = next == null;
            if (!current.hasNext() && exhausted) {
                return Optional.empty();
            }
        }
    }

    private void checkCancellation() {
        if (cancellationToken.isCancelled() || Thread.currentThread().isInterrupted()) {
            throw new CancelledException("VediSMM pagination was cancelled", null);
        }
    }
}
