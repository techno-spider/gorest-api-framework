package com.automation.interview.beginner;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class JsonArrayTest {

    @Test
    public void validateArraySize() {
        given().baseUri("https://gorest.in/public/v2")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .body("$", hasSize(greaterThan(0)));
    }

    @Test
    public void validateFirstUser() {
        given().baseUri("https://gorest.in/public/v2")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .body("[0].id", notNullValue())
               .body("[0].name", not(emptyString()))
               .body("[0].email", containsString("@"))
               .body("id", everyItem(notNullValue()))
               .body("status", everyItem(notNullValue()))
               .body("status", hasItem("active"))
               .body("status", hasItem("inactive"));
    }

    @Test
    public void validateUsersArray() {
        given().baseUri("https://gorest.in/public/v2")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .body("$", hasSize(greaterThan(0)))
               .body("name", everyItem(notNullValue()))
               .body("id", everyItem(notNullValue()))
               .body("id", everyItem(greaterThan(1000)))
               .body("email", everyItem(containsString("@")))
               .body("email", everyItem(endsWith(".com")))
               .body("status", hasItem("active"))
               .body("gender", everyItem(anyOf(equalTo("male"), equalTo("female"))));

    }
}
