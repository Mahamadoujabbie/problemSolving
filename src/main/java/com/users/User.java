package com.users;


import com.commons.BaseEntity;
import com.users.dto.Create;
import com.users.dto.CreateResponse;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Getter
@Setter
public class User extends BaseEntity implements UserDetails {

    private String fullName;
    private String userName;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    @Override
    @NullMarked
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(userRole.toString()));
    }

    @Override
    @NullMarked
    public String getUsername() {
        return this.userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }


    public User toEntity(Create create) {
        User user = new User();
        user.setUserName(create.getUserName());
        user.setFullName(create.getFullName());
        user.setUserRole(UserRole.valueOf(create.getUserRole()));
        user.setPassword(create.getPassword());
        return user;
    }

    public CreateResponse toDTO(User user) {
        CreateResponse createResponse = new CreateResponse();
        createResponse.setId(user.uuid);
        createResponse.setStatusCode(HttpStatus.OK);
        createResponse.setMessage("new user created");
        return createResponse;
    }
}
