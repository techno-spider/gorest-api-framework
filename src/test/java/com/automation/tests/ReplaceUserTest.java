package com.automation.tests;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import com.automation.models.user.ReplaceUserRequest;
import com.automation.models.user.UserRequest;
import com.automation.models.user.UserResponse;
import com.automation.services.UserService;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ReplaceUserTest {

    @Test
    public void shouldReplaceExistingUser() {

        // Create
        UserRequest createRequest = UserRequest.builder()
                                               .name("Steve")
                                               .email("steve" + System.currentTimeMillis() + "@gmail.com")
                                               .gender(Gender.MALE)
                                               .status(Status.ACTIVE)
                                               .build();

        UserResponse created = UserService.createUser(createRequest);

        // Replace
        ReplaceUserRequest replaceRequest = ReplaceUserRequest.builder()
                                                              .name("Emma Watson")
                                                              .email("emma" + System.currentTimeMillis() + "@gmail.com")
                                                              .gender(Gender.FEMALE)
                                                              .status(Status.INACTIVE)
                                                              .build();

        UserResponse updated = UserService.replaceUser(created.id(), replaceRequest);

        // Asserts
        Assert.assertEquals(updated.name(), replaceRequest.name());
        Assert.assertEquals(updated.email(), replaceRequest.email());
        Assert.assertEquals(updated.gender(), replaceRequest.gender());
        Assert.assertEquals(updated.status(), replaceRequest.status());

        // Verify from server
        UserResponse fetched = UserService.getUserById(created.id());

        Assert.assertEquals(fetched.name(), replaceRequest.name());
        Assert.assertEquals(fetched.email(), replaceRequest.email());
        Assert.assertEquals(fetched.gender(), replaceRequest.gender());
        Assert.assertEquals(fetched.status(), replaceRequest.status());
    }
}
