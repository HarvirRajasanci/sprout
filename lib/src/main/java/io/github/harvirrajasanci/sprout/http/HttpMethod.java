package io.github.harvirrajasanci.sprout.http;

/**
 * The set of HTTP methods Sprout currently supports.
 *
 * Used by {@link Request} to represent the method of an incoming request,
 * and by the router to match registered routes against incoming requests.
 */
public enum HttpMethod {
    /** Retrieve a resource. Should not have side effects. */
    GET,

    /** Create a new resource, or submit data to be processed. */
    POST,

    /** Replace an existing resource entirely with the given data. */
    PUT,

    /** Remove a resource. */
    DELETE,

    /** Partially update an existing resource. */
    PATCH,

    /** Like GET, but the response should have no body — headers only. */
    HEAD,

    /** Describe the communication options available for a resource. */
    OPTIONS
}
