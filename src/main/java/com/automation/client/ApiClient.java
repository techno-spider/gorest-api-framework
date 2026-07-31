package com.automation.client;

import com.automation.config.ConfigManager;
import com.automation.constants.HttpConstants;
import com.automation.enums.ConfigKey;
import com.automation.enums.HttpMethod;
import com.automation.models.http.ApiRequest;
import com.automation.specs.RequestSpecFactory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {

    private ApiClient() {}


    public static Response get(ApiRequest<?> request) {
        return execute(HttpMethod.GET, request);
    }

    public static Response post(ApiRequest<?> request) {
        return execute(HttpMethod.POST, request);
    }

    public static Response put(ApiRequest<?> request) {
        return execute(HttpMethod.PUT, request);
    }

    public static Response patch(ApiRequest<?> request) {
        return execute(HttpMethod.PATCH, request);
    }

    public static Response delete(ApiRequest<?> request) {
        return execute(HttpMethod.DELETE, request);
    }

    private static Response execute(HttpMethod method, ApiRequest<?> apiRequest) {

        RequestSpecification requestSpecification = RestAssured.given()
                                                               .spec(RequestSpecFactory.getRequestSpec());

        applyAuthentication(requestSpecification, apiRequest);
        applyHeaders(requestSpecification, apiRequest);
        applyQueryParams(requestSpecification, apiRequest);
        applyPathParams(requestSpecification, apiRequest);
        applyRequestBody(requestSpecification, apiRequest);

        return switch (method) {
            case GET -> requestSpecification.get(apiRequest.getEndpoint());
            case POST -> requestSpecification.post(apiRequest.getEndpoint());
            case PUT -> requestSpecification.put(apiRequest.getEndpoint());
            case PATCH -> requestSpecification.patch(apiRequest.getEndpoint());
            case DELETE -> requestSpecification.delete(apiRequest.getEndpoint());
        };
    }

    private static void applyAuthentication(RequestSpecification requestSpecification, ApiRequest<?> apiRequest) {
        if (apiRequest.isRequiresAuthentication()) {
            requestSpecification.header(HttpConstants.AUTHORIZATION,
                                        HttpConstants.BEARER + ConfigManager.getString(ConfigKey.ACCESS_TOKEN));
        }
    }

    private static void applyHeaders(RequestSpecification requestSpecification, ApiRequest<?> apiRequest) {
        if (apiRequest.getHeaders() != null && !apiRequest.getHeaders()
                                                          .isEmpty()) {
            requestSpecification.headers(apiRequest.getHeaders());
        }
    }

    private static void applyQueryParams(RequestSpecification requestSpecification, ApiRequest<?> apiRequest) {

        if (apiRequest.getQueryParams() != null && !apiRequest.getQueryParams()
                                                              .isEmpty()) {

            requestSpecification.queryParams(apiRequest.getQueryParams());
        }
    }

    private static void applyPathParams(RequestSpecification requestSpecification, ApiRequest<?> apiRequest) {

        if (apiRequest.getPathParams() != null && !apiRequest.getPathParams()
                                                             .isEmpty()) {

            requestSpecification.pathParams(apiRequest.getPathParams());
        }
    }

    private static void applyRequestBody(RequestSpecification requestSpecification, ApiRequest<?> apiRequest) {

        if (apiRequest.getBody() != null) {
            requestSpecification.body(apiRequest.getBody());
        }
    }
}
