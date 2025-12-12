package com.example.automation.api.helpers;

import java.util.function.Supplier;

public class RetryPolicy {
    public static <T> T retry(Supplier<T> action, int attempts, long initialDelayMs) {
        long delay = initialDelayMs;
        for (int i = 1; i <= attempts; i++) {
            try {
                return action.get();
            } catch (Throwable t) {
                if (i == attempts) throw t;
                try { Thread.sleep(delay); } catch (InterruptedException ignored) {}
                delay *= 2; // exponential backoff
            }
        }
        throw new IllegalStateException("Unreachable");
    }
}
