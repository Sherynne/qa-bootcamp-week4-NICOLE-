
package io.tana.bootcamp.api;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class LegacyToolshopApiTest {

    private static final String BASE_URL =
            "https://api.practicesoftwaretesting.com";

    @Test
    void productListReturnsOk() {
        given()
            .when()
                .get(BASE_URL + "/products")
            .then()
                .statusCode(200);
    }

    @Test
    void firstProductHasAnId() {
        String firstProductId = given()
            .when()
                .get(BASE_URL + "/products")
            .then()
                .statusCode(200)
                .extract()
                .path("data[0].id");

        assert firstProductId != null && !firstProductId.isEmpty();
    }

    @Test
    void firstProductCanBeRetrieved() {
        String productId = given()
            .when()
                .get(BASE_URL + "/products")
            .then()
                .statusCode(200)
                .extract()
                .path("data[0].id");

        given()
            .when()
                .get(BASE_URL + "/products/" + productId)
            .then()
                .statusCode(200)
                .body("id", equalTo(productId));
    }

    @Test
    void productCountIsGreaterThanZero() {
        given()
            .when()
                .get(BASE_URL + "/products")
            .then()
                .statusCode(200)
                .body("total", greaterThan(0));
    }

    @Test
    void brandsReturnOk() {
        given()
            .when()
                .get(BASE_URL + "/brands")
            .then()
                .statusCode(200)
                .body(notNullValue());
    }

    @Test
    void categoriesReturnOk() {
        given()
            .when()
                .get(BASE_URL + "/categories")
            .then()
                .statusCode(200)
                .body(notNullValue());
    }
}
