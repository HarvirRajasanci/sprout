package io.github.harvirrajasanci.sprout.routing;

import io.github.harvirrajasanci.sprout.http.Request;
import io.github.harvirrajasanci.sprout.http.Response;

/**
 * The functional interface handlers implement to respond to a matched route.
 *
 * Users register routes with a lambda matching this signature, e.g.:
 * <pre>
 *     router.get("/users/{id}", (req, res) -> res.body("user " + req.getPath()));
 * </pre>
 */
@FunctionalInterface
public interface Handler {

    /**
     * Handles a single matched request.
     *
     * @param request  the incoming, already-parsed request
     * @param response the response to populate — status, headers, and body
     */
    void handle(Request request, Response response);
}
