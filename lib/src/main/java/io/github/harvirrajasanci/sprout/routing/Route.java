package io.github.harvirrajasanci.sprout.routing;

import io.github.harvirrajasanci.sprout.http.HttpMethod;

/**
 * Represents a single registered route: the HTTP method it responds to,
 * the path pattern it matches against (which may include path parameters,
 * e.g. "/users/{id}"), and the handler to invoke when a request matches.
 */
public class Route {

    private final HttpMethod method;
    private final String pathPattern;
    private final Handler handler;

    /**
     * @param method      the HTTP method this route responds to (GET, POST, etc.)
     * @param pathPattern the path pattern to match against, e.g. "/users/{id}"
     * @param handler     the handler to invoke when a request matches this route
     */
    public Route(HttpMethod method, String pathPattern, Handler handler) {
        this.method = method;
        this.pathPattern = pathPattern;
        this.handler = handler;
    }

    /** @return the HTTP method this route responds to */
    public HttpMethod getMethod() {
        return method;
    }

    /** @return the path pattern this route matches against */
    public String getPathPattern() {
        return pathPattern;
    }

    /** @return the handler to invoke when a request matches this route */
    public Handler getHandler() {
        return handler;
    }
}
