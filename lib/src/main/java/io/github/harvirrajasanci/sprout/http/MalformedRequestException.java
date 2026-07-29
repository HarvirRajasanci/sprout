package io.github.harvirrajasanci.sprout.http;

/**
 * Thrown when an incoming HTTP request is malformed and cannot be parsed —
 * e.g. a request line missing the path or version, or a header line with no colon.
 */
public class MalformedRequestException extends RuntimeException {
    public MalformedRequestException(String message) {
        super(message);
    }
}
