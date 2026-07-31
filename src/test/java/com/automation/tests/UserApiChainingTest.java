package com.automation.tests;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import com.automation.models.user.UpdateUserRequest;
import com.automation.models.user.UserRequest;
import com.automation.models.user.UserResponse;
import com.automation.services.UserService;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.Test;

@Slf4j
public class UserApiChainingTest {

    @Test
    public void shouldCreateUserAndFetchById() {
        // create user
        UserRequest request = UserRequest.builder()
                                         .name("John Doe")
                                         .email("john" + System.currentTimeMillis() + "@gmail.com")
                                         .gender(Gender.MALE)
                                         .status(Status.ACTIVE)
                                         .build();

        // Act
        UserResponse createdUser = UserService.createUser(request);

        UserResponse fetchedUser = UserService.getUserById(createdUser.id());

        // Assert
        Assert.assertNotNull(createdUser.id());
        Assert.assertEquals(fetchedUser.id(), createdUser.id());
        Assert.assertEquals(fetchedUser.name(), createdUser.name());
        Assert.assertEquals(fetchedUser.email(), createdUser.email());
        Assert.assertEquals(fetchedUser.gender(), createdUser.gender());
        Assert.assertEquals(fetchedUser.status(), createdUser.status());

        log.info("Test Pass");
    }

    @Test
    public void shouldUpdateUserName() {

        // ======== Create ======== //
        UserRequest createRequest = UserRequest.builder()
                                               .name("Steve")
                                               .email("steve" + System.currentTimeMillis() + "@gmail.com")
                                               .gender(Gender.MALE)
                                               .status(Status.ACTIVE)
                                               .build();
        UserResponse createdUser = UserService.createUser(createRequest);

        // ======== Update ======== //
        UpdateUserRequest updatedRequest = UpdateUserRequest.builder()
                                                            .name("John Smith")
                                                            .build();
        UserResponse updateUser = UserService.updateUser(createdUser.id(), updatedRequest);

        // ======== Assertions ======== //
        Assert.assertEquals(updateUser.id(), createdUser.id());
        Assert.assertEquals(updateUser.name(), "John Smith");
        Assert.assertEquals(updateUser.email(), createdUser.email());

    }

    @Test
    public void shouldPerformCompleteUserLifecycle() {

        // ======== CREATE ======== //
        UserRequest createRequest = UserRequest.builder()
                                               .name("Steve")
                                               .email("steve" + System.currentTimeMillis() + "@gmail.com")
                                               .gender(Gender.MALE)
                                               .status(Status.ACTIVE)
                                               .build();

        UserResponse createdUser = UserService.createUser(createRequest);

        Assert.assertNotNull(createdUser.id());

        // ======== GET ======== //
        UserResponse fetchedUser = UserService.getUserById(createdUser.id());

        Assert.assertEquals(fetchedUser.id(), createdUser.id());
        Assert.assertEquals(fetchedUser.name(), createRequest.getName());

        // ======== UPDATE ======== //
        UpdateUserRequest updateRequest = UpdateUserRequest.builder()
                                                           .name("John Smith")
                                                           .build();

        UserService.updateUser(createdUser.id(), updateRequest);

        // ======== GET AGAIN ======== //
        UserResponse updatedUser = UserService.getUserById(createdUser.id());

        Assert.assertEquals(updatedUser.name(), "John Smith");

        // ======== DELETE ======== //
        UserService.deleteUser(createdUser.id());

        // ======== VERIFY DELETE ======== //
        Response response = UserService.getUserByIdResponse(createdUser.id());

        Assert.assertEquals(response.statusCode(), 404);

        log.info("TEST PASSED. User lifecycle completed successfully.");
    }
}
