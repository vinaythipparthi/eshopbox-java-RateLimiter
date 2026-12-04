# Thread-Safe Java Rate Limiter

A simple, thread-safe rate limiter implemented in Java. It restricts the number of requests that can be accepted within a one-second time window.

## Features

- Configurable requests-per-second limit.
- Thread-safe request handling using Java synchronization.
- Rejects requests after the configured limit is reached.
- Automatically resets the request counter when a new second begins.
- Validates the configured limit.
- Includes unit tests and concurrent-request testing.

## Tech Stack

- Java 25
- Maven
- JUnit 5

## Project Structure

```text
eshopbox-java-RateLimiter/
├── src/
│   ├── main/java/com/eshopbox/ratelimiter/
│   │   └── RateLimiter.java
│   └── test/java/com/eshopbox/ratelimiter/
│       └── RateLimiterTest.java
├── screenshots/
├── pom.xml
├── README.md
└── .gitignore
```

## How It Works

The rate limiter maintains a request counter for the current second.

- If a new second begins, the counter resets.
- If the request count is below the configured limit, the request is accepted.
- If the limit has been reached, the request is rejected.
- The configured limit determines the maximum number of successful requests per second.

## Usage

```java
RateLimiter rateLimiter = new RateLimiter(5);

boolean allowed = rateLimiter.allowRequest();

if (allowed) {
    System.out.println("Request accepted");
} else {
    System.out.println("Request rejected");
}
```

The example allows up to 5 requests per second.

## Thread Safety

The `allowRequest()` method is declared as `synchronized`.

This ensures that only one thread at a time can execute the method on the same RateLimiter instance.

The following operations are protected by synchronization:

1. Checking the current second.
2. Resetting the request counter when a new second begins.
3. Checking whether the request limit has been reached.
4. Incrementing the counter when a request is accepted.

This prevents race conditions when multiple threads attempt to access the rate limiter simultaneously.

All threads sharing the same rate limit must use the same RateLimiter instance.

## Run Tests

Make sure Maven is installed, then execute:

```bash
mvn clean test
```

## Test Coverage

- Request limit enforcement.
- Concurrent requests from multiple threads.
- Invalid rate-limit configuration.

## Assumptions and Limitations

- The implementation uses a fixed one-second window based on the system clock.
- Requests close to a second boundary may create short bursts across two consecutive windows.
- The rate limiter maintains state within a single JVM. Multiple application instances would require shared state.
- The rate limit is maintained per RateLimiter instance.
- The assignment does not specify whether the limit should be enforced per user, per API channel, or globally. This implementation applies the limit per instance.

## Design Note

This implementation uses a fixed-window counter with Java synchronization to ensure thread-safe request handling. It is designed for a single JVM instance.
