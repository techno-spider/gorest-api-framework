package com.automation.interview.beginner;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

@Slf4j
public class JsonPathTest {

    @Test
    public void extractUsingJsonPath() {

        Response response = given().baseUri("https://gorest.in/public/v2")
                                   .when()
                                   .get("/users")
                                   .then()
                                   .statusCode(200)
                                   .extract()
                                   .response();

        JsonPath jsonPath = response.jsonPath();

        // Extract first username
        String firstName = jsonPath.getString("[0].name");
        System.out.println("First Name: " + firstName);

        // Extract first ID
        int firstId = jsonPath.getInt("[0].id");
        System.out.println("First ID: " + firstId);

        // Extract All IDs
        List<Integer> allIds = jsonPath.getList("id");
        System.out.println("All IDs: " + allIds);

        // Extract All Names
        List<Object> allNames = jsonPath.getList("name");
        System.out.println("All Names: " + allNames);

        // Number of users
        List<Object> users = jsonPath.getList("$");
        System.out.println("Number of Users: " + users.size());

        // Extract entire first user object
        Map<Object, Object> firstUser = jsonPath.getMap("[0]");
        System.out.println("First User: " + firstUser);

        // Extract all emails
        List<String> allEmails = jsonPath.getList("email", String.class);
        System.out.println("All Emails: " + allEmails);
    }
}
