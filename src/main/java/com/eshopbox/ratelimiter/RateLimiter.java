package com.eshopbox.ratelimiter;

public class RateLimiter {

    private final int limit;
    private long currentSecond;
    private int requestCount;

    public RateLimiter(int limit) {

        if (limit <= 0) {
            throw new IllegalArgumentException(
                    "Limit must be greater than zero"
            );
        }

        this.limit = limit;
        this.currentSecond = System.currentTimeMillis() / 1000;
        this.requestCount = 0;
    }

    public synchronized boolean allowRequest() {

        long now = System.currentTimeMillis() / 1000;

        // Check whether a new second has started
        if (now > currentSecond) {
            currentSecond = now;
            requestCount = 0;
        }

        // Check whether the request limit is reached
        if (requestCount >= limit) {
            return false;
        }

        // Allow the request and increment the counter
        requestCount++;

        return true;
    }
}
