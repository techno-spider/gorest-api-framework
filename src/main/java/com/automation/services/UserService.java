package com.automation.services;

import com.automation.client.ApiClient;
import com.automation.endpoints.UserEndPoints;
import com.automation.mapper.ResponseMapper;
import com.automation.models.http.ApiRequest;
import com.automation.models.user.ReplaceUserRequest;
import com.automation.models.user.UpdateUserRequest;
import com.automation.models.user.UserRequest;
import com.automation.models.user.UserResponse;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

public final class UserService {

    private UserService() {}

    /* Get all users */
    public static List<UserResponse> getAllUsers() {
        ApiRequest<Void> request = ApiRequest.<Void>builder()
                                             .endpoint(UserEndPoints.USERS)
                                             .build();
        return ResponseMapper.toList(ApiClient.get(request), 200, UserResponse[].class);
    }

    /* create user (POST)*/
    public static UserResponse createUser(UserRequest userRequest) {
        ApiRequest<UserRequest> request = ApiRequest.<UserRequest>builder()
                                                    .endpoint(UserEndPoints.USERS)
                                                    .body(userRequest)
                                                    .requiresAuthentication(true)
                                                    .build();
        return ResponseMapper.toObject(ApiClient.post(request), 201, UserResponse.class);
    }

    /* Get user by ID (GET)*/
    public static UserResponse getUserById(Long userId) {
        ApiRequest<Void> request = ApiRequest.<Void>builder()
                                             .endpoint(UserEndPoints.USER_BY_ID)
                                             .pathParams(Map.of("id", userId))
                                             .build();

        return ResponseMapper.toObject(ApiClient.get(request), 200, UserResponse.class);
    }

    /* update user by ID (PATCH)*/
    public static UserResponse updateUser(Long userId, UpdateUserRequest request) {
        ApiRequest<UpdateUserRequest> apiRequest = ApiRequest.<UpdateUserRequest>builder()
                                                             .endpoint(UserEndPoints.USER_BY_ID)
                                                             .pathParams(Map.of("id", userId))
                                                             .body(request)
                                                             .requiresAuthentication(true)
                                                             .build();
        return ResponseMapper.toObject(ApiClient.patch(apiRequest), 200, UserResponse.class);
    }

    /* Delete user (DELETE)*/
    public static void deleteUser(Long userId) {
        var request = ApiRequest.<Void>builder()
                                .endpoint(UserEndPoints.USER_BY_ID)
                                .pathParams(Map.of("id", userId))
                                .requiresAuthentication(true)
                                .build();

        ApiClient.delete(request)
                 .then()
                 .statusCode(204);
    }

    public static Response getUserByIdResponse(Long userId) {
        ApiRequest<Void> request = ApiRequest.<Void>builder()
                                             .endpoint(UserEndPoints.USER_BY_ID)
                                             .pathParams(Map.of("id", userId))
                                             .build();

        return ApiClient.get(request);
    }

    /* replace user (PUT)*/
    public static UserResponse replaceUser(Long userId, ReplaceUserRequest request) {
        ApiRequest<ReplaceUserRequest> apiRequest = ApiRequest.<ReplaceUserRequest>builder()
                                                              .endpoint(UserEndPoints.USER_BY_ID)
                                                              .pathParams(Map.of("id", userId))
                                                              .body(request)
                                                              .requiresAuthentication(true)
                                                              .build();

        return ResponseMapper.toObject(ApiClient.put(apiRequest), 200, UserResponse.class);
    }
}
