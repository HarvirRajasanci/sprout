package io.github.harvirrajasanci.sprout.http;

import java.util.Map;
import java.util.HashMap;

/**
 * Represents an outgoing HTTP response, built up fluently by a handler.
 *
 * Unlike {@link Request}, which is parsed once and immutable, a Response is
 * mutable and designed to be constructed step by step:
 * <pre>
 *     new Response().status(200).header("Content-Type", "text/plain").body("Hello, World!");
 * </pre>
 * Once fully built, {@link #toHttpString()} serializes it into raw HTTP wire format
 * ready to be written directly to a socket's output stream.
 */
public class Response {

    private int statusCode;
    private Map<String, String> headers;
    private String body;

    /**
     * Constructs a Response with sensible defaults: status 200, no extra headers,
     * and an empty body. Callers customize it via the fluent builder methods.
     */
    public Response() {
        this.statusCode = 200;
        this.headers = new HashMap<>();
        this.body = "";
    }

    /** @return the headers map, so callers/builders can read or modify it directly */
    public Map<String, String> getHeaders(){
        return this.headers;
    }

    /**
     * Sets the HTTP status code (e.g. 200, 404, 500).
     *
     * @param statusCode the status code to set
     * @return this Response, to allow method chaining
     */
    public Response status(int statusCode) {
        this.statusCode = statusCode;
        return this;
    }

    /**
     * Adds or overwrites a single response header.
     *
     * @param headerName  the header name, e.g. "Content-Type"
     * @param headerValue the header value, e.g. "text/plain"
     * @return this Response, to allow method chaining
     */
    public Response header(String headerName, String headerValue) {
        getHeaders().put(headerName, headerValue);
        return this;
    }

    /**
     * Sets the response body.
     *
     * @param body the body text to send
     * @return this Response, to allow method chaining
     */
    public Response body(String body) {
        this.body = body;
        return this;
    }

    /**
     * Looks up the standard HTTP reason phrase for the current status code
     * (e.g. 200 -> "OK", 404 -> "Not Found"). Falls back to "Unknown" for
     * any status code not yet explicitly handled.
     *
     * @return the reason phrase matching this Response's current status code
     */
    private String reasonPhrase() {
        switch (statusCode) {
            case 200: return "OK";
            case 404: return "Not Found";
            case 500: return "Internal Server Error";
            default: return "Unknown";
        }
    }

    /**
     * Serializes this Response into a raw HTTP/1.1 response, ready to be
     * written directly to a socket's output stream.
     *
     * Produces, in order: the status line, an automatically-computed
     * Content-Length header, any additional headers, a blank line marking
     * the end of headers, and finally the body.
     *
     * @return the fully formatted HTTP response as a String
     */
    public String toHttpString() {
        StringBuilder sb = new StringBuilder();

        // 1. status line, e.g. "HTTP/1.1 200 OK\r\n"
        sb.append("HTTP/1.1 ").append(statusCode).append(" ").append(reasonPhrase()).append("\r\n");

        // 2. Content-Length header, computed automatically from body length
        //    so callers never have to calculate or remember to set it themselves
        sb.append("Content-Length: ").append(body.length()).append("\r\n");

        // 3. any additional headers the caller set via .header(...)
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\r\n");
        }

        // 4. blank line — this is how HTTP signals "headers are done"
        sb.append("\r\n");

        // 5. the response body itself
        sb.append(body);

        return sb.toString();
    }
}
