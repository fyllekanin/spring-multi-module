package com.example.it;

import com.example.RestServiceApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = RestServiceApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class GreetingControllerIT {

    @LocalServerPort
    int port;

    @Test
    void greetsByName() {
        String body = RestClient.create("http://localhost:" + port)
                .get().uri("/greeting?name=Spring")
                .retrieve()
                .body(String.class);

        assertThat(body).isEqualTo("{\"message\":\"Hello, Spring!\"}");
    }

    @Test
    void greetsWorldByDefault() {
        String body = RestClient.create("http://localhost:" + port)
                .get().uri("/greeting")
                .retrieve()
                .body(String.class);

        assertThat(body).isEqualTo("{\"message\":\"Hello, World!\"}");
    }
}
