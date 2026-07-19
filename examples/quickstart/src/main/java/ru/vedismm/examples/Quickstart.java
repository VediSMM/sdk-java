package ru.vedismm.examples;

import java.util.Map;
import ru.vedismm.sdk.ClientConfig;
import ru.vedismm.sdk.VediSMM;
import ru.vedismm.sdk.helper.Idempotency;
import ru.vedismm.sdk.model.CallOptions;

/** Compile-only quickstart; it performs no production request. */
public final class Quickstart {
    private Quickstart() {}

    public static void main(String[] args) {
        String token = System.getenv("VEDISMM_ACCESS_TOKEN");
        if (token == null || token.isBlank()) {
            System.out.println("Set VEDISMM_ACCESS_TOKEN before making API calls.");
            return;
        }
        try (VediSMM sdk = new VediSMM(ClientConfig.builder().accessToken(token).build())) {
            CallOptions publish = CallOptions.builder()
                    .path("id", 42)
                    .idempotencyKey(Idempotency.newKey())
                    .jsonBody(Map.of("version", 1))
                    .build();
            System.out.println(sdk);
            System.out.println("Prepared publish options: " + publish.path().keySet());
        }
    }
}
