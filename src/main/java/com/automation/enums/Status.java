package com.automation.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum Status {

    ACTIVE("active"), INACTIVE("inactive");

    private final String value;


    Status(String value) {this.value = value;}

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Status fromValue(String value) {
        return Arrays.stream(values())
                     .filter(s -> s.value.equalsIgnoreCase(value))
                     .findFirst()
                     .orElseThrow(() -> new IllegalArgumentException("Unknown status: " + value));
    }
}
