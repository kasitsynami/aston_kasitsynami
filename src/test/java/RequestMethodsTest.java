package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RequestMethodsTest extends BaseTest {

    @Test
    void testGet() {
        given()
                .queryParam("foo", "bar")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo", equalTo("bar"))
                .body("url", containsString("foo=bar"));
    }

    @Test
    void testPost() {
        String body = "{\"name\":\"Ivan\"}";

        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo(body))
                .body("headers.content-type", containsString("application/json"));
    }

    @Test
    void testPut() {
        String body = "{\"name\":\"Ivan\"}";

        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("data", equalTo(body))
                .body("headers.content-type", containsString("application/json"));
    }

    @Test
    void testPatch() {
        String body = "{\"name\":\"Ivan\"}";

        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("data", equalTo(body))
                .body("headers.content-type", containsString("application/json"));
    }

    @Test
    void testDelete() {
        given()
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("url", containsString("/delete"));
    }
}