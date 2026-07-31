package com.automation.mapper;

import io.restassured.response.Response;

import java.util.Arrays;
import java.util.List;

public final class ResponseMapper {

    private ResponseMapper() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Maps a response body to a single object.
     */
    public static <T> T toObject(Response response, int expectedStatus, Class<T> clazz) {
        response.then()
                .statusCode(expectedStatus);
        return response.as(clazz);

    }

    /**
     * Maps a response body to a list of objects.
     * <p>
     * Example:
     * List<UserResponse> users =
     * ResponseMapper.toList(response, 200, UserResponse[].class);
     * <p>
     * List<ErrorResponse> errors =
     * ResponseMapper.toList(response, 422, ErrorResponse[].class);
     */
    public static <T> List<T> toList(Response response, int expectedStatus, Class<T[]> clazz) {
        response.then()
                .statusCode(expectedStatus);
        return Arrays.asList(response.as(clazz));
    }

    /**
     * Returns the raw Rest Assured response.
     * Useful for negative scenarios or custom validations.
     */
    public static Response toResponse(Response response, int expectedStatus) {
        response.then()
                .statusCode(expectedStatus);
        return response;
    }

}
