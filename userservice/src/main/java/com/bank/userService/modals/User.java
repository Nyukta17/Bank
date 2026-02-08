package com.bank.userService.modals;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(unique = true,nullable = false)
    private String username;
    @Column(nullable=false)
    private String passwordHash;
    @Column(unique = true,nullable = false)
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String dataOfBirth;
    private Boolean isActive = true;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name="user_roles",
            joinColumns = @JoinColumn(name="user_is"),
            inverseJoinColumns = @JoinColumn(name="role_id")
    )
    private Set<Role> roles = new HashSet<>();


}
