package ru.vedismm.sdk;

import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.time.Clock;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.DoubleSupplier;
import ru.vedismm.sdk.error.ConfigurationException;

/** Immutable secure VediSMM client configuration. */
public final class ClientConfig {
    public static final URI PRODUCTION_BASE_URI = URI.create("https://vedismm.ru/api/v1");

    private final URI baseUri;
    private final TokenProvider tokenProvider;
    private final HttpClient httpClient;
    private final ExecutorService asyncExecutor;
    private final boolean ownsAsyncExecutor;
    private final Duration timeout;
    private final int maxRetries;
    private final Duration retryBaseDelay;
    private final Duration maxRetryDelay;
    private final long maxResponseBytes;
    private final long maxErrorBytes;
    private final Sleeper sleeper;
    private final DoubleSupplier random;
    private final Clock clock;

    private ClientConfig(Builder builder) {
        this.baseUri = normalizeBaseUri(builder.baseUri);
        this.tokenProvider = builder.tokenProvider;
        this.timeout = positive(builder.timeout, "timeout");
        this.retryBaseDelay = positive(builder.retryBaseDelay, "retry base delay");
        this.maxRetryDelay = positive(builder.maxRetryDelay, "maximum retry delay");
        if (builder.maxRetries < 0) {
            throw new ConfigurationException("maximum retries must not be negative");
        }
        if (builder.maxResponseBytes <= 0 || builder.maxErrorBytes <= 0) {
            throw new ConfigurationException("response body limits must be positive");
        }
        this.maxRetries = builder.maxRetries;
        this.maxResponseBytes = builder.maxResponseBytes;
        this.maxErrorBytes = builder.maxErrorBytes;
        this.sleeper = Objects.requireNonNull(builder.sleeper, "sleeper");
        this.random = Objects.requireNonNull(builder.random, "random");
        this.clock = Objects.requireNonNull(builder.clock, "clock");

        if (builder.asyncExecutor == null) {
            this.asyncExecutor = Executors.newFixedThreadPool(4, daemonThreadFactory());
            this.ownsAsyncExecutor = true;
        } else {
            this.asyncExecutor = builder.asyncExecutor;
            this.ownsAsyncExecutor = false;
        }

        if (builder.httpClient == null) {
            this.httpClient = HttpClient.newBuilder()
                    .connectTimeout(builder.connectTimeout)
                    .followRedirects(HttpClient.Redirect.NEVER)
                    .executor(asyncExecutor)
                    .version(HttpClient.Version.HTTP_2)
                    .build();
        } else {
            if (builder.httpClient.followRedirects() != HttpClient.Redirect.NEVER) {
                closeOwnedExecutor();
                throw new ConfigurationException("injected HttpClient must use Redirect.NEVER");
            }
            this.httpClient = builder.httpClient;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public URI baseUri() {
        return baseUri;
    }

    TokenProvider tokenProvider() {
        return tokenProvider;
    }

    HttpClient httpClient() {
        return httpClient;
    }

    ExecutorService asyncExecutor() {
        return asyncExecutor;
    }

    boolean ownsAsyncExecutor() {
        return ownsAsyncExecutor;
    }

    Duration timeout() {
        return timeout;
    }

    int maxRetries() {
        return maxRetries;
    }

    Duration retryBaseDelay() {
        return retryBaseDelay;
    }

    Duration maxRetryDelay() {
        return maxRetryDelay;
    }

    long maxResponseBytes() {
        return maxResponseBytes;
    }

    long maxErrorBytes() {
        return maxErrorBytes;
    }

    Sleeper sleeper() {
        return sleeper;
    }

    DoubleSupplier random() {
        return random;
    }

    Clock clock() {
        return clock;
    }

    private void closeOwnedExecutor() {
        if (ownsAsyncExecutor) {
            asyncExecutor.shutdownNow();
        }
    }

    private static Duration positive(Duration value, String name) {
        if (value == null || value.isZero() || value.isNegative()) {
            throw new ConfigurationException(name + " must be positive");
        }
        return value;
    }

    private static URI normalizeBaseUri(URI value) {
        if (value == null || !value.isAbsolute() || value.getHost() == null) {
            throw new ConfigurationException("base URI must be absolute and include a host");
        }
        if (!"https".equalsIgnoreCase(value.getScheme()) && !"http".equalsIgnoreCase(value.getScheme())) {
            throw new ConfigurationException("base URI scheme must be HTTPS");
        }
        if (value.getUserInfo() != null || value.getQuery() != null || value.getFragment() != null) {
            throw new ConfigurationException("base URI must not contain credentials, query, or fragment");
        }
        if ("http".equalsIgnoreCase(value.getScheme()) && !isLoopback(value.getHost())) {
            throw new ConfigurationException("cleartext base URI is allowed only for loopback tests");
        }
        String text = value.toString();
        while (text.endsWith("/")) {
            text = text.substring(0, text.length() - 1);
        }
        return URI.create(text);
    }

    private static boolean isLoopback(String host) {
        if ("localhost".equalsIgnoreCase(host)) {
            return true;
        }
        try {
            return InetAddress.getByName(host).isLoopbackAddress();
        } catch (UnknownHostException ignored) {
            return false;
        }
    }

    private static ThreadFactory daemonThreadFactory() {
        AtomicInteger number = new AtomicInteger();
        return runnable -> {
            Thread thread = new Thread(runnable, "vedismm-java-" + number.incrementAndGet());
            thread.setDaemon(true);
            return thread;
        };
    }

    /** Builder with secure production defaults. */
    public static final class Builder {
        private URI baseUri = PRODUCTION_BASE_URI;
        private TokenProvider tokenProvider;
        private HttpClient httpClient;
        private ExecutorService asyncExecutor;
        private Duration connectTimeout = Duration.ofSeconds(10);
        private Duration timeout = Duration.ofSeconds(30);
        private int maxRetries = 2;
        private Duration retryBaseDelay = Duration.ofMillis(200);
        private Duration maxRetryDelay = Duration.ofSeconds(5);
        private long maxResponseBytes = 16L * 1024 * 1024;
        private long maxErrorBytes = 64L * 1024;
        private Sleeper sleeper = duration -> Thread.sleep(duration.toMillis());
        private DoubleSupplier random = Math::random;
        private Clock clock = Clock.systemUTC();

        private Builder() {}

        public Builder baseUri(URI value) {
            this.baseUri = value;
            return this;
        }

        public Builder accessToken(String value) {
            validateToken(value);
            this.tokenProvider = () -> value;
            return this;
        }

        public Builder tokenProvider(TokenProvider value) {
            this.tokenProvider = Objects.requireNonNull(value, "token provider");
            return this;
        }

        public Builder httpClient(HttpClient value) {
            this.httpClient = Objects.requireNonNull(value, "HTTP client");
            return this;
        }

        public Builder asyncExecutor(ExecutorService value) {
            this.asyncExecutor = Objects.requireNonNull(value, "async executor");
            return this;
        }

        public Builder connectTimeout(Duration value) {
            this.connectTimeout = positive(value, "connect timeout");
            return this;
        }

        public Builder timeout(Duration value) {
            this.timeout = value;
            return this;
        }

        public Builder maxRetries(int value) {
            this.maxRetries = value;
            return this;
        }

        public Builder retryBaseDelay(Duration value) {
            this.retryBaseDelay = value;
            return this;
        }

        public Builder maxRetryDelay(Duration value) {
            this.maxRetryDelay = value;
            return this;
        }

        public Builder maxResponseBytes(long value) {
            this.maxResponseBytes = value;
            return this;
        }

        public Builder maxErrorBytes(long value) {
            this.maxErrorBytes = value;
            return this;
        }

        public Builder sleeper(Sleeper value) {
            this.sleeper = value;
            return this;
        }

        public Builder random(DoubleSupplier value) {
            this.random = value;
            return this;
        }

        public Builder clock(Clock value) {
            this.clock = value;
            return this;
        }

        public ClientConfig build() {
            return new ClientConfig(this);
        }

        public VediSMMClient buildClient() {
            return new VediSMMClient(build());
        }
    }

    static void validateToken(String value) {
        if (value == null
                || value.isBlank()
                || value.length() > 4096
                || value.chars().anyMatch(ch -> ch <= 32 || ch == 127)) {
            throw new ConfigurationException("access token must be non-empty printable ASCII without whitespace");
        }
    }
}
