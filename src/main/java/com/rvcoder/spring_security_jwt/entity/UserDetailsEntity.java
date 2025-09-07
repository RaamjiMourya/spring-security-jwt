package com.rvcoder.spring_security_jwt.entity;

import com.rvcoder.spring_security_jwt.enums.RoleTypes;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class UserDetailsEntity implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer userID;
    @Setter
    private String userName;
    @Getter
    @Setter
    private String email;
    @Setter
    private String userPassword;
    @Getter
    @Setter
    private Long phoneNumber;
    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    private RoleTypes roleTypes;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(RoleTypes.ADMIN.toString()));
    }

    @Override
    public String getPassword() {
        return this.userPassword;
    }

    @Override
    public String getUsername() {
        return this.email;
    }
}
