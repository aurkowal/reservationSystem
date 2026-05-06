package pl.coderslab.reservationsystem.controllers;


import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserControllerTest {

    @LocalServerPort
    int port;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;
        RestAssured.basePath = "/users";
    }

    // =========================
    // POST /users
    // =========================
    @Test
    void shouldCreateUser() {

        String userJson = """
            {
              "name": "Jan",
              "email": "jan.kowalski@example.com"
            }
            """;

        given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(userJson)
                .when()
                .post()
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("name", equalTo("Jan"))
                .body("email", equalTo("jan.kowalski@example.com"));
    }

    // =========================
    // GET /users
    // =========================
    @Test
    void shouldReturnAllUsers() {

        given()
                .when()
                .get()
                .then()
                .statusCode(200)
                .body("$", is(not(empty())))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue());
    }

    // =========================
    // GET /users/{id}
    // =========================
    @Test
    void shouldReturnUserById() {

        // najpierw tworzymy usera
        Long userId =
                given()
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .body("""
                            {
                              "name": "Anna",
                              "email": "anna.nowak@example.com"
                            }
                            """)
                        .when()
                        .post()
                        .then()
                        .extract()
                        .path("id");

        // potem pobieramy po ID
        given()
                .when()
                .get("/{id}", userId)
                .then()
                .statusCode(200)
                .body("id", equalTo(userId.intValue()))
                .body("name", equalTo("Anna"))
                .body("email", equalTo("anna.nowak@example.com"));
    }
}