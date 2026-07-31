package com.automation.tests;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import com.automation.models.user.UserRequest;
import com.automation.models.user.UserResponse;
import com.automation.services.UserService;
import org.testng.Assert;
import org.testng.annotations.Test;


public class CreateUserTest {

    @Test
    public void shouldCreateUser() {

        UserRequest request = UserRequest.builder()
                                         .name("Steve")
                                         .email("steve" + System.currentTimeMillis() + "@gmail.com")
                                         .gender(Gender.MALE)
                                         .status(Status.ACTIVE)
                                         .build();

        UserResponse user = UserService.createUser(request);


        Assert.assertNotNull(user.id());
        Assert.assertEquals(user.name(), request.getName());
        Assert.assertEquals(user.email(), request.getEmail());
        Assert.assertEquals(user.gender(), request.getGender());
        Assert.assertEquals(user.status(), request.getStatus());
    }
}
