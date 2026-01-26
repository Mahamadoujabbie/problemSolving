package com.users;

import com.users.dto.Create;
import com.users.dto.CreateResponse;
import com.users.dto.LoginResponse;
import com.users.dto.Login;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserApi {
    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<CreateResponse> create(@RequestBody @Valid Create create) {
        return  userService.creat(create);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid Login login){
        return userService.login(login);
    }
}
