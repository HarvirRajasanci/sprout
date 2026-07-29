# 🌱 Sprout

**🚧 Work in Progress** — actively being built. See status below for what's done vs. planned.

A lightweight, from-scratch HTTP framework for Java — built directly on raw sockets, with no Netty, no Jetty, no Spring underneath. The goal: understand exactly what's needed to serve HTTP by building it, and end up with something genuinely fast to spin up small APIs and prototypes with.

```java
Sprout app = Sprout.create();
app.get("/users/{id}", (req, res) -> res.json(Map.of("id", req.pathParam("id"))));
app.start(8080);
```

## Why

Spring Boot is powerful but heavy for quick APIs and prototyping — dependency injection, auto-configuration, and annotation processing add real ceremony for small projects. Lighter options like Javalin exist, but they're still built on top of an existing server (Jetty). Sprout is built from raw TCP sockets up: its own HTTP parser, router, concurrency model, and (eventually) its own event loop — no existing HTTP server underneath.

## Status

- [x] Project scaffolding
- [ ] Raw socket server
- [ ] HTTP request parsing
- [ ] Response building
- [ ] Routing (with path params)
- [ ] Concurrency: thread-per-connection → virtual threads
- [ ] Concurrency: custom NIO event loop
- [ ] Four-way benchmark: thread-per-connection vs. virtual threads vs. custom event loop vs. Netty/Javalin
- [ ] Middleware chain
- [ ] JSON support
- [ ] Demo app
- [ ] Published as a dependency (JitPack)

## Install

*(Coming once v0.1.0 is tagged — will be available via JitPack.)*

```kotlin
repositories {
    maven { url = uri("https://jitpack.io") }
}
dependencies {
    implementation("com.github.HarvirRajasanci:sprout:v0.1.0")
}
```

## Design goals

- **No existing HTTP server underneath** — sockets and parsing are built from scratch
- **Minimal, no-magic API** — no annotations, no reflection-based configuration
- **Virtual-threads-first**, with a custom NIO event loop as a benchmarked alternative
- **Benchmarked, not assumed** — concurrency model tradeoffs backed by real numbers, not guesses

## Benchmarks

*(Coming in the concurrency phase — will compare thread-per-connection, virtual threads, a custom `Selector`-based event loop, and a Netty/Javalin reference server.)*

## License

MIT
