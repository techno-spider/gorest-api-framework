package com.automation.models.user;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserResponse(Long id, String name, String email, Gender gender, Status status) {
}
