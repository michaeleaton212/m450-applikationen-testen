package ch.tbz.m450.testing.tools;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentApiTest {

    @LocalServerPort
    private int port;

    @Test
    void getsStudents() {
        given()
            .port(port)
        .when()
            .get("/students")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("name", hasItem("Jonas"))
            .body("email", hasItem("jonas@tbz.ch"));
    }

    @Test
    void createsStudent() {
        String name = "Mila Muster";
        String email = "mila-" + UUID.randomUUID() + "@example.test";

        given()
            .port(port)
            .contentType(ContentType.JSON)
            .body(Map.of("name", name, "email", email))
        .when()
            .post("/students")
        .then()
            .statusCode(200)
            .body(emptyString());

        // Der POST liefert keinen Body. In der Liste prüfen wir den gespeicherten Schüler.
        given()
            .port(port)
        .when()
            .get("/students")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("find { it.email == '%s' }.name".formatted(email), equalTo(name));
    }
}
