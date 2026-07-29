package io.github.harvirrajasanci.sprout.http;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResponseTest {

    @Test
    void buildsSimpleOkResponse() {
        Response response = new Response().status(200).body("Hello, World!");

        String http = response.toHttpString();

        assertTrue(http.startsWith("HTTP/1.1 200 OK\r\n"));
        assertTrue(http.contains("Content-Length: 13\r\n"));
        assertTrue(http.endsWith("Hello, World!"));
    }
}
