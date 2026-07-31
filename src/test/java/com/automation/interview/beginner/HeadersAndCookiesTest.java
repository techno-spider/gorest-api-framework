package com.automation.interview.beginner;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class HeadersAndCookiesTest {

    @Test
    public void validateHeaders() {
        Response response = given().baseUri("https://gorest.in/public/v2")
                                   .when()
                                   .get("/users")
                                   .then()
                                   .statusCode(200)
                                   .header("Content-Type", containsString("application/json"))
                                   .header("Server", equalTo("Vercel"))
                                   .header("X-Pagination-Limit", equalTo("10"))
                                   .extract()
                                   .response();

        System.out.println(response.getHeaders());
        System.out.println(response.getCookies());
    }

    @Test
    public void extractHeader() {
        Response response = given().baseUri("https://gorest.in/public/v2")
                                   .when()
                                   .get("/users");
        response.getHeaders()
                .forEach(System.out::println);
        //System.out.println(response.getCookies());
    }

    @Test
    public void validateContentType() {
        given().baseUri("https://gorest.in/public/v2")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .header("Content-Type", containsString("application/json"));
    }

    @Test
    public void validateServerHeader() {
        given().baseUri("https://gorest.in/public/v2")
               .when()
               .get("/users")
               .then()
               .statusCode(200)
               .header("Server", equalTo("Vercel"));
    }
}
