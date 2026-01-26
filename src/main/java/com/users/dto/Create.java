package com.users.dto;

import com.users.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Create {
    @NotBlank
    private String fullName;
    @Email
    private String userName;
    @NotBlank
    private String password;
    @NotBlank
    private String userRole;
}
