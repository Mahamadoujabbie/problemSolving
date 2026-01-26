package com.seeder;

import com.securities.PasswordHasher;
import com.users.UserRole;
import com.users.UserRepository;
import com.users.User;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;



@RequiredArgsConstructor
@Component
public class Seeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    @Value("${seeder.fullName} ")
    private String fullName;
    @Value("${seeder.password}")
    private  String password;
    @Value("${seeder.username}")
    private String username;
    @Value("${seeder.role}")
    private String role;


    @Override
    @NullMarked
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User user = new User();
            user.setFullName(fullName);
            user.setPassword(passwordHasher.passwordEncoder().encode(password));
            user.setUserName(username);
            user.setUserRole(UserRole.valueOf(role));
            user.createdAt = LocalDateTime.now();
            userRepository.save(user);
        }
    }
}
