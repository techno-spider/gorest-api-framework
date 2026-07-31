package com.automation.interview.beginner;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

public class GetUserTest {

    private static final Logger log = LoggerFactory.getLogger(GetUserTest.class);

    @Test
    public void shouldGetAllUsers() {

        Response response = RestAssured.given()
                                       .baseUri("https://gorest.in/public/v2")
                                       .when()
                                       .get("/users")
                                       .then()
                                       .statusCode(200)
                                       .extract()
                                       .response();

        // print all users
        response.prettyPrint();
        // Assertions
        Assert.assertTrue(response.time() < 2000);

        // logs
        log.info("Response Headers: {}", response.headers()); // headers
        log.info("Status Line: {}", response.statusLine()); // status line
        log.info("Response Time: {} ms", response.timeIn(TimeUnit.MILLISECONDS)); // response time
        log.info("Content-Type Header: {}", response.contentType()); // content-type header
        log.info("Response Body Length: {}",
                 response.asString()
                         .length());

    }

    @Test
    public void shouldGetSingleUser() {

        Response response = RestAssured.given()
                                       .baseUri("https://gorest.in/public/v2")
                                       .when()
                                       .get("/users/1002")
                                       .then()
                                       .statusCode(200)
                                       .extract()
                                       .response();

        response.prettyPrint();

        Assert.assertEquals(response.jsonPath()
                                    .getInt("id"), 1002);
        Assert.assertEquals(response.jsonPath()
                                    .getString("name"), "Priya Mehta");
        Assert.assertEquals(response.jsonPath()
                                    .getString("gender"), "female");
        Assert.assertEquals(response.jsonPath()
                                    .getString("status"), "active");
    }


    /* Using pathParam() to bind the id*/
    @Test
    public void validateSingleUser() {

        int userId = 1002;

        Response response = RestAssured.given()
                                       .baseUri("https://gorest.in/public/v2")
                                       .pathParam("id", userId)
                                       .when()
                                       .get("/users/{id}")
                                       .then()
                                       .statusCode(200)
                                       .extract()
                                       .response();

        response.prettyPrint();

        // Assertions
        Assert.assertEquals(response.jsonPath()
                                    .getInt("id"), userId);
        Assert.assertEquals(response.jsonPath()
                                    .getString("name"), "Priya Mehta");
        Assert.assertEquals(response.jsonPath()
                                    .getString("gender"), "female");
        Assert.assertEquals(response.jsonPath()
                                    .getString("status"), "active");
    }
}
