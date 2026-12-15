package ru.vedismm.examples;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import ru.vedismm.sdk.ClientConfig;
import ru.vedismm.sdk.VediSMM;
import ru.vedismm.sdk.helper.Idempotency;
import ru.vedismm.sdk.model.CallOptions;
import ru.vedismm.sdk.model.VkPhotoLayout;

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
            // Replace these IDs before passing the options to sdk.posts().checkPostConstraints().
            CallOptions constraints = CallOptions.empty().withJsonBody(Map.of(
                    "account_ids", List.of(42),
                    "media_ids", List.of(101, 102),
                    "vk_photo_layout", VkPhotoLayout.GRID));
            System.out.println(new ObjectMapper().valueToTree(constraints.jsonBody()).toString());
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
