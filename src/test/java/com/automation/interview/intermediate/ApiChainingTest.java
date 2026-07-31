package com.automation.interview.intermediate;

/*
 * 1. Create User
 * 2. Get User
 * 3. Update User
 * 4. Verify Updated User
 * 5. Delete User
 * 6. Verify Delete User
 * */

import io.restassured.http.ContentType;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Slf4j
public class ApiChainingTest {

    private static final String TOKEN = "6e99c46d189241325e050ec266a0419532515b0d840ffa7b8098df2d0f9c89cc";
    private static final String BASE_URI = "https://gorest.in/public/v2";

    @Test
    public void crudOperationsUsingApiChaining() {

        /*
         * 1. Create User
         * */
        UserRequest userRequest = new UserRequest();
        userRequest.setName("James Smith");
        userRequest.setEmail("james" + System.currentTimeMillis() + "@gmail.com");
        userRequest.setGender("male");
        userRequest.setStatus("active");

        UserResponse createdUser = given().baseUri(BASE_URI)
                                          .header("Authorization", "Bearer " + TOKEN)
                                          .contentType(ContentType.JSON)
                                          .body(userRequest)
                                          .when()
                                          .post("/users")
                                          .then()
                                          .statusCode(201)
                                          .extract()
                                          .as(UserResponse.class);

        // Get Created User ID
        Integer userId = createdUser.getId();

        Assert.assertNotNull(createdUser.getId());
        Assert.assertEquals(createdUser.getName(), "James Smith");
        log.info("Created User ID: {}", userId);
        log.info("User created successfully");

        /*
         * 2. Get User by ID
         * */
        UserResponse fetchedUser = given().baseUri(BASE_URI)
                                          .pathParam("id", userId)
                                          .when()
                                          .get("/users/{id}")
                                          .then()
                                          .statusCode(200)
                                          .extract()
                                          .as(UserResponse.class);

        Assert.assertEquals(fetchedUser.getId(), userId);
        Assert.assertEquals(fetchedUser.getName(), "James Smith");
        Assert.assertEquals(fetchedUser.getStatus(), "active");
        log.info("Successfully Get the User by ID");
        log.info("Fetched Username: {}", fetchedUser.getName());

        /*
         * 3. Update User
         * */
        UpdateUserRequest updateUserRequest = UpdateUserRequest.builder()
                                                               .name("Steve Rogers")
                                                               .build();

        UserResponse updatedUser = given().baseUri(BASE_URI)
                                          .header("Authorization", "Bearer " + TOKEN)
                                          .contentType(ContentType.JSON)
                                          .pathParam("id", userId)
                                          .body(updateUserRequest)
                                          .when()
                                          .patch("/users/{id}")
                                          .then()
                                          .statusCode(200)
                                          .extract()
                                          .as(UserResponse.class);

        Assert.assertEquals(updatedUser.getName(), "Steve Rogers");
        log.info("Updated Username: {}", updatedUser.getName());

        /*
         * 4. Verify Update User
         * */
        UserResponse verifyUpdatedUser = given().baseUri(BASE_URI)
                                                .pathParam("id", userId)
                                                .when()
                                                .get("/users/{id}")
                                                .then()
                                                .statusCode(200)
                                                .extract()
                                                .as(UserResponse.class);

        Assert.assertEquals(verifyUpdatedUser.getName(), "Steve Rogers");

        /*
         * 5. Delete User
         * */
        given().baseUri(BASE_URI)
               .header("Authorization", "Bearer " + TOKEN)
               .pathParam("id", userId)
               .when()
               .delete("/users/{id}")
               .then()
               .statusCode(204);

        log.info("User Deleted Successfully");

        /*
         * 6. Verify Delete User
         * */
        given().baseUri(BASE_URI)
               .pathParam("id", userId)
               .when()
               .get("/users/{id}")
               .then()
               .statusCode(404);

        log.info("Verified User Deletion");
    }
}
