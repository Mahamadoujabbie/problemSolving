package com.users.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.util.UUID;

@Getter
@Setter
public class CreateResponse {
    private UUID id;
    private String message;
    private HttpStatus statusCode;
}
