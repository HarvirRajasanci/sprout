package io.github.harvirrajasanci.sprout.http;

import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.StringReader;
import static org.junit.jupiter.api.Assertions.*;

class RequestTest {

    @Test
    void parsesSimpleGetRequest() throws Exception {
        String raw = "GET / HTTP/1.1\r\n\r\n";
        BufferedReader reader = new BufferedReader(new StringReader(raw));

        Request request = Request.parse(reader);

        assertEquals(HttpMethod.GET, request.getMethod());
        assertEquals("/", request.getPath());
        assertEquals("HTTP/1.1", request.getHttpVersion());
    }

    @Test
    void parsesRequestWithHeaders() throws Exception {
        String raw = "GET /users HTTP/1.1\r\n"
                   + "Host: localhost:8080\r\n"
                   + "Accept: */*\r\n"
                   + "\r\n";
        BufferedReader reader = new BufferedReader(new StringReader(raw));

        Request request = Request.parse(reader);

        assertEquals("localhost:8080", request.getHeader("Host"));
        assertEquals("*/*", request.getHeader("Accept"));
    }

    @Test
    void throwsOnMalformedRequestLine() {
        String raw = "GET HTTP/1.1\r\n\r\n"; // missing the path entirely
        BufferedReader reader = new BufferedReader(new StringReader(raw));

        assertThrows(MalformedRequestException.class, () -> {
            Request.parse(reader);
        });
    }

    @Test
        void throwsOnMalformedHeaderLine() {
            String raw = "GET / HTTP/1.1\r\n"
                       + "NotAValidHeaderLine\r\n"
                       + "\r\n";
            BufferedReader reader = new BufferedReader(new StringReader(raw));
            assertThrows(MalformedRequestException.class, () -> {
                Request.parse(reader);
            });
        }
}
