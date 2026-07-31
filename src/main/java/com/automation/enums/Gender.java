package com.automation.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum Gender {

    MALE("male"), FEMALE("female");

    private final String value;


    Gender(String value) {this.value = value;}

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Gender fromValue(String value) {
        return Arrays.stream(values())
                     .filter(g -> g.value.equalsIgnoreCase(value))
                     .findFirst()
                     .orElseThrow(() -> new IllegalArgumentException("Unknown gender: " + value));
    }
}
