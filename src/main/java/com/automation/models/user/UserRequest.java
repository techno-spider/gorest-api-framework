package com.automation.models.user;

import com.automation.enums.Gender;
import com.automation.enums.Status;
import lombok.*;

@Getter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    private String name;
    private String email;
    private Gender gender;
    private Status status;
}
