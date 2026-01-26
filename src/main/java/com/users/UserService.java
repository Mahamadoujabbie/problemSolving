package com.users;

import com.securities.jwtConfig.JWT;
import com.users.dto.Create;
import com.users.dto.CreateResponse;
import com.users.dto.LoginResponse;
import com.users.dto.Login;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final JWT jwt;
    private final AuthenticationManager authenticationManager;

    public ResponseEntity<LoginResponse> login(Login login) {
        User user = userRepository.findByUserName(login.getUsername()).orElseThrow(
                ()-> new UsernameNotFoundException("Username not found")
        );
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword())
        );

        if (!authentication.isAuthenticated())
        {
            throw new RuntimeException("User not authenticated");
        }

           LoginResponse response = new LoginResponse();
           response.setToken(jwt.generateToken(user));
           response.setStatusCode(HttpStatus.OK);
            return ResponseEntity.ok(response);
    }

    public ResponseEntity<CreateResponse> creat(Create create) {
        if (userRepository.existsByUserName(create.getUserName())){
            CreateResponse response = new CreateResponse();
            response.setStatusCode(HttpStatus.BAD_REQUEST);
            response.setMessage("Username already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        User user = userRepository.save(new User().toEntity(create));
        return ResponseEntity.ok(new User().toDTO(user));
    }
}
