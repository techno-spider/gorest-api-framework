package com.automation.interview.intermediate;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public record UpdateUserRequest(String name, String email, Gender gender, Status status) {
}
