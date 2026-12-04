
package com.eshopbox.ratelimiter;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RateLimiterTest {

    @Test
    void shouldAllowOnlyLimitedRequests() {
        RateLimiter limiter = new RateLimiter(5);

        int allowed = 0;

        for (int i = 0; i < 10; i++) {
            if (limiter.allowRequest()) {
                allowed++;
            }
        }

        assertEquals(5, allowed);
    }

    @Test
    void shouldHandleConcurrentRequests() throws InterruptedException {
        int limit = 10;
        int numberOfThreads = 100;

        RateLimiter limiter = new RateLimiter(limit);
        AtomicInteger allowedCount = new AtomicInteger(0);

        CountDownLatch ready = new CountDownLatch(numberOfThreads);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(numberOfThreads);

        for (int i = 0; i < numberOfThreads; i++) {
            new Thread(() -> {
                ready.countDown();

                try {
                    start.await();

                    if (limiter.allowRequest()) {
                        allowedCount.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            }).start();
        }

        ready.await();
        start.countDown();
        done.await();

        assertEquals(limit, allowedCount.get());
    }

    @Test
    void shouldRejectInvalidLimit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new RateLimiter(0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new RateLimiter(-5)
        );
    }
}
