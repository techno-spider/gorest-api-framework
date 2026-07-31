package com.automation.specs;

import com.automation.config.ConfigManager;
import com.automation.enums.ConfigKey;
import com.automation.filters.ApiLoggingFilter;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {

    private static final RequestSpecification BASE_REQUEST_SPEC = createBaseRequestSpecification();

    private RequestSpecFactory() {}

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder().addRequestSpecification(BASE_REQUEST_SPEC)
                                       .build();
    }

    private static RequestSpecification createBaseRequestSpecification() {
        return new RequestSpecBuilder().setBaseUri(ConfigManager.getString(ConfigKey.BASE_URL))
                                       .setContentType(ContentType.JSON)
                                       .setAccept(ContentType.JSON)
                                       .addFilter(new ApiLoggingFilter())
                                       .build();
    }
}
