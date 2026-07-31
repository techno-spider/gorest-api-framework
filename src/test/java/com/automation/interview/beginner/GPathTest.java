package com.automation.interview.beginner;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class GPathTest {

    @Test
    public void gPathValidation() {

        Response response = given().baseUri("https://gorest.in/public/v2")
                                   .when()
                                   .get("/users")
                                   .then()
                                   .statusCode(200)
                                   .extract()
                                   .response();

        //response.prettyPrint();


        // All Inactive users
        List<Object> inactiveUsers = response.jsonPath()
                                             .getList("findAll {it.status == 'inactive'}");
        inactiveUsers.forEach(System.out::println);

        System.out.println("==================================");

        // get mail ids of all active users
        System.out.println("Active users mail IDs: ");
        List<Object> activeUsersEmail = response.jsonPath()
                                                .getList("findAll {it.status == 'active'}.email");
        activeUsersEmail.forEach(System.out::println);

        System.out.println("==================================");

        // All male users
        List<Object> maleUsers = response.jsonPath()
                                         .getList("findAll {it.gender == 'male'}");
        maleUsers.forEach(System.out::println);
        System.out.println("Count of male users: " + maleUsers.size());

        System.out.println("==================================");

        // Extract user IDs greater than 1005
        System.out.println("Extract user IDs greater than 1005:");
        List<Object> result = response.jsonPath()
                                      .getList("findAll {it.id > 1005}.name");
        result.forEach(System.out::println);
    }
}
