package com.automation.interview.beginner;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;

public class QueryParamTest {

    @Test
    public void getActiveUser() {
        Response response = given().baseUri("https://gorest.in/public/v2")
                                   .queryParam("status", "active")
                                   .when()
                                   .get("/users")
                                   .then()
                                   .statusCode(200)
                                   .extract()
                                   .response();

        response.jsonPath()
                .getList("status")
                .forEach(System.out::println);
    }

    // Validate all Active status
    @Test
    public void validateActiveStatus() {
        given().baseUri("https://gorest.in/public/v2")
               .queryParam("status", "active")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .body("status", everyItem(equalTo("active")));
    }

    @Test
    public void shouldFilterActiveFemaleUsers() {
        given().baseUri("https://gorest.in/public/v2")
               .queryParam("status", "active")
               .queryParam("gender", "female")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .body("status", everyItem(equalTo("active")))
               .body("gender", everyItem(equalTo("female")));
    }
}
