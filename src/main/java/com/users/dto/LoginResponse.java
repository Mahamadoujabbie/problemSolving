package com.users.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class LoginResponse {
    private String token;
    private HttpStatus statusCode;
}
