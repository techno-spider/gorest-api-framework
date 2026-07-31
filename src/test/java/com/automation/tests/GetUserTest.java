package com.automation.tests;

import com.automation.enums.Status;
import com.automation.models.user.UserResponse;
import com.automation.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
public class GetUserTest {

    @Test
    public void shouldGetAllUsers() {

        List<UserResponse> users = UserService.getAllUsers();

        Assert.assertFalse(users.isEmpty());

        UserResponse firstUser = users.getFirst();

        Assert.assertNotNull(firstUser.id());
        Assert.assertNotNull(firstUser.name());
        Assert.assertNotNull(firstUser.email());
    }

    /*Extract all active users from the response and validate that every active user has a valid email address.*/
    @Test
    public void shouldValidateActiveUsersHaveValidEmail() {

        List<UserResponse> users = UserService.getAllUsers();

        Assert.assertFalse(users.isEmpty());

        users.forEach(user -> {

            Assert.assertNotNull(user.id());

            Assert.assertNotNull(user.name());

            Assert.assertFalse(user.name()
                                   .isBlank());

            Assert.assertNotNull(user.gender());

            Assert.assertNotNull(user.status());

            if (user.status() == Status.ACTIVE) {

                Assert.assertNotNull(user.email());

                Assert.assertTrue(user.email()
                                      .matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"));
            }
        });
    }

    /*Verify that there are no duplicate email addresses in the response?*/
    @Test
    public void shouldNotContainDuplicateEmails() {
        List<UserResponse> users = UserService.getAllUsers();

        Map<String, Long> duplicates = users.stream()
                                            .map(UserResponse::email)
                                            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        duplicates.entrySet()
                  .stream()
                  .filter(entry -> entry.getValue() > 1)
                  .forEach(entry -> Assert.fail("Duplicate Email: " + entry.getKey() + " Count: " + entry.getValue()));
    }

    /*Validate that the users are sorted by ID in ascending order.*/
    @Test
    public void shouldReturnUsersSortedById() {
        // get all users
        List<UserResponse> users = UserService.getAllUsers();
        Assert.assertFalse(users.isEmpty(), "Users list should not be empty.");

        // Extract IDs
        List<Long> actualIds = users.stream()
                                    .map(UserResponse::id)
                                    .toList();

        log.info("Actual IDs: {}", actualIds);

        // Expected sorted IDs
        List<Long> expectedIds = new ArrayList<>(actualIds);
        expectedIds.sort(Comparator.naturalOrder());
        log.info("Expected sorted IDs: {}", expectedIds);

        // Assert
        Assert.assertEquals(actualIds, expectedIds, "Users are not sorted by ID in ascending order.");
        log.info("Users are sorted by ID in ascending order.");
    }

    /*Validate that the API does not return duplicate IDs.*/
    @Test
    public void shouldNotContainDuplicateUserIds() {
        // get all users
        List<UserResponse> users = UserService.getAllUsers();
        Assert.assertFalse(users.isEmpty(), "Users list should not be empty.");

        Set<Long> uniqueIds = new HashSet<>();

        for (UserResponse user : users) {
            Assert.assertTrue(uniqueIds.add(user.id()), "Duplicate User ID found: " + user.id());
        }

        log.info("No duplicate User ID found.");
    }
}
