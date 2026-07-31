package com.automation.models.http;

import lombok.Builder;
import lombok.Getter;

import java.util.Collections;
import java.util.Map;

@Getter
@Builder
public class ApiRequest<T> {

    private String endpoint;
    private T body;
    private Map<String, String> headers;
    private Map<String, Object> queryParams;

    @Builder.Default
    private boolean requiresAuthentication = false;

    @Builder.Default
    private Map<String, Object> pathParams = Collections.emptyMap();
}
