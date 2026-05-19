package io.quarkiverse.quarkus.security.webauthn.spc.it;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class SecurityWebauthnSpcResourceTest {

    @Test
    public void testHelloEndpoint() {
        given()
                .when().get("/security-webauthn-spc")
                .then()
                .statusCode(200)
                .body(is("Hello security-webauthn-spc"));
    }
}
