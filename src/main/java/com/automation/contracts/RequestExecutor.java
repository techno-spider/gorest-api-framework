package com.automation.contracts;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

@FunctionalInterface
public interface RequestExecutor {

    Response execute(RequestSpecification requestSpecification, String endpoint);
}
