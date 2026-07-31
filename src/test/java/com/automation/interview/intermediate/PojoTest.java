package com.automation.interview.intermediate;

import io.restassured.http.ContentType;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Random;
import java.util.UUID;

import static io.restassured.RestAssured.given;

@Slf4j
public class PojoTest {

    private static final String TOKEN = "6e99c46d189241325e050ec266a0419532515b0d840ffa7b8098df2d0f9c89cc";

    @Test
    public void createUserUsingPojo() {

        String uuid = UUID.randomUUID()
                          .toString()
                          .substring(0, 5);
        log.info("Random String: {}", uuid);

        UserRequest request = new UserRequest("Mike", "mike" + uuid + "@gmail.com", "male", "active");

        UserResponse response = given().baseUri("https://gorest.in/public/v2")
                                       .header("Authorization", "Bearer " + TOKEN)
                                       .contentType(ContentType.JSON)
                                       .body(request)
                                       .when()
                                       .post("/users")
                                       .then()
                                       .statusCode(201)
                                       .extract()
                                       .as(UserResponse.class);

        Assert.assertNotNull(response.getId());
        Assert.assertEquals(response.getName(), "Mike");
        Assert.assertNotNull(response.getEmail());
        log.info("Email from Server Response: {}", response.getEmail());
        log.info("Test Passed");
    }
}
