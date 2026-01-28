package com.jk.user_authentication_system.entity;

import com.jk.user_authentication_system.enums.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String email;

    private String password;

    private String name;

    @Enumerated(EnumType.STRING)
    private Role role = Role.ROLE_USER;
}
