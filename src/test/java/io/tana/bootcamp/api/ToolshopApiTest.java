
package io.tana.bootcamp.api;

import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

class ToolshopApiTest {

    private static final String BASE_URL =
        "https://api-with-bugs.practicesoftwaretesting.com";

    private String cartId;

    @Test
    void productListReturnsOkAndAtLeastOneProduct() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/products")
        .then()
            .statusCode(200)
            .body("total", greaterThan(0));
    }

    @Test
    void unknownCartReturnsNotFound() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/carts/00000000-0000-0000-0000-000000000000")
        .then()
            .statusCode(404);
    }

    @Test
    void creatingACartReturnsAnId() {
        cartId = given()
            .baseUri(BASE_URL)
        .when()
            .post("/carts")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .extract().path("id");
    }

    @AfterEach
    void deleteTheCart() {
        if (cartId != null) {
            given()
                .baseUri(BASE_URL)
            .when()
                .delete("/carts/" + cartId)
            .then()
                .statusCode(204);

            cartId = null;
        }
    }
}
