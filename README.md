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
- Synchronization ensures that concurrent threads cannot update the counter simultaneously.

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

## Run Tests

Make sure Maven is installed, then execute:

```bash
mvn clean test
```

## Test Coverage

- Request limit enforcement.
- Concurrent requests from multiple threads.
- Invalid rate-limit configuration.

## Design Note

This implementation uses a fixed-window approach based on the system clock. It is designed for a single JVM instance. Multiple application instances would require shared rate-limit state.
