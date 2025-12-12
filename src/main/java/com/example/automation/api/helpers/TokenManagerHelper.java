package com.example.automation.api.helpers;

import java.time.Instant;
import java.util.concurrent.locks.ReentrantLock;

public class TokenManagerHelper {
    private static String token;
    private static Instant expiry = Instant.EPOCH;
    private static final ReentrantLock lock = new ReentrantLock();

    // TTL margin to proactively refresh (seconds)
    private static final long REFRESH_MARGIN_SEC = 30;

    public static String getToken() {
        if (token == null || Instant.now().isAfter(expiry.minusSeconds(REFRESH_MARGIN_SEC))) {
            lock.lock();
            try {
                if (token == null || Instant.now().isAfter(expiry.minusSeconds(REFRESH_MARGIN_SEC))) {
                    refreshToken();
                }
            } finally {
                lock.unlock();
            }
        }
        return token;
    }

    private static void refreshToken() {
        // Example - replace with real token fetch logic (call auth endpoint)
        TokenResponse resp = fetchNewToken();
        token = resp.getAccessToken();
        expiry = Instant.now().plusSeconds(resp.getExpiresIn());
    }

    private static TokenResponse fetchNewToken() {
        // TODO: call your auth endpoint (RestAssured or CommonApiClient)
        // This is a placeholder with a 15 minute expiry
        TokenResponse r = new TokenResponse();
        r.setAccessToken("dummy-token-" + System.currentTimeMillis());
        r.setExpiresIn(15 * 60);
        return r;
    }

    // simple DTO
    static class TokenResponse {
        private String accessToken;
        private long expiresIn;
        public String getAccessToken() { return accessToken; }
        public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
        public long getExpiresIn() { return expiresIn; }
        public void setExpiresIn(long expiresIn) { this.expiresIn = expiresIn; }
    }
}
