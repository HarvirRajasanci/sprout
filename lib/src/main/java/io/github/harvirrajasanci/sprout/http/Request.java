package io.github.harvirrajasanci.sprout.http;

import java.io.BufferedReader;
import java.util.Map;
import java.util.HashMap;
import java.io.IOException;

/**
 * Represents a parsed HTTP request.
 *
 * Holds the method, path, HTTP version, headers, query parameters, and body
 * of an incoming request. Instances are built via {@link #parse(BufferedReader)},
 * which reads the raw request line and headers directly off the socket's input stream.
 */
public class Request {

    private final HttpMethod method;
    private final String path;
    private final String httpVersion;
    private final Map<String, String> headers;
    private final Map<String, String> queryParams;
    private final String body;

    /**
     * Constructs a fully-populated Request.
     *
     * @param method       the HTTP method (GET, POST, etc.)
     * @param path         the request path, e.g. "/users/123"
     * @param httpVersion  the HTTP version string, e.g. "HTTP/1.1"
     * @param headers      map of header name -> header value
     * @param queryParams  map of query parameter name -> value (currently unused, reserved for later phases)
     * @param body         the request body, or an empty string if none
     */
    public Request(
        HttpMethod method,
        String path,
        String httpVersion,
        Map<String, String> headers,
        Map<String, String> queryParams,
        String body
    ) {
        this.method = method;
        this.path = path;
        this.httpVersion = httpVersion;
        this.headers = headers;
        this.queryParams = queryParams;
        this.body = body;
    }

    /** @return the HTTP method of this request */
    public HttpMethod getMethod() {
        return method;
    }

    /** @return the request path, e.g. "/users/123" */
    public String getPath() {
        return path;
    }

    /** @return the HTTP version string, e.g. "HTTP/1.1" */
    public String getHttpVersion() {
        return httpVersion;
    }

    /** @return all headers as a map of header name -> value */
    public Map<String, String> getHeaders() {
        return headers;
    }

    /** @return all query parameters as a map of name -> value */
    public Map<String, String> getQueryParams() {
        return queryParams;
    }

    /** @return the request body, or an empty string if none was sent */
    public String getBody() {
        return body;
    }

    /**
     * Convenience lookup for a single header by name.
     *
     * @param headerName the header name to look up, e.g. "Host"
     * @return the header's value, or null if not present
     */
    public String getHeader(String headerName) {
        return headers.get(headerName);
    }

    /**
     * Parses a raw HTTP request directly off the given reader.
     *
     * Expects the standard HTTP wire format:
     * <pre>
     * METHOD PATH VERSION
     * Header-Name: Header-Value
     * Header-Name: Header-Value
     * (blank line)
     * body (not yet parsed here)
     * </pre>
     *
     * @param reader a reader wrapping the socket's input stream
     * @return a populated Request built from the parsed data
     * @throws IOException if reading from the underlying stream fails
     */
    public static Request parse(BufferedReader reader) throws IOException {
        // --- Step 1: parse the request line (e.g. "GET /users/123 HTTP/1.1") ---
        String requestLine = reader.readLine();
        String[] requestParts = requestLine.split(" ");

        if (requestParts.length < 3) {
            throw new MalformedRequestException("Malformed request line: " + requestLine);
        }

        // requestParts[0] = method, requestParts[1] = path, requestParts[2] = httpVersion
        HttpMethod method = HttpMethod.valueOf(requestParts[0]);

        // --- Step 2: parse headers, one per line, until a blank line signals "headers done" ---
        Map<String, String> headers = new HashMap<>();
        String line;
        while (!(line = reader.readLine()).isEmpty()) {
            // split on the FIRST colon only, since header values (e.g. "Host: localhost:8080")
            // can themselves contain colons
            String[] headerParts = line.split(":", 2);

            if (headerParts.length < 2) {
                throw new MalformedRequestException("Malformed header line: " + line);
            }

            String headerName = headerParts[0].trim();
            String headerValue = headerParts[1].trim();
            headers.put(headerName, headerValue);
        }

        // --- Step 3: build and return the Request ---
        // queryParams and body are left empty/blank for now — filled in during later phases
        return new Request(method, requestParts[1], requestParts[2], headers, new HashMap<>(), "");
    }
}
