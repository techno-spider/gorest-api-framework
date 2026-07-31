package com.automation.models.user;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import lombok.Builder;

@Builder
public record ReplaceUserRequest(String name, String email, Gender gender, Status status) {
}
