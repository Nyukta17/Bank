package com.bank.userService.implementation;

import com.bank.userService.Interface.UserService;
import com.bank.userService.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserServiceImp(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void deleteUser() {

    }

    @Override
    public void registerUser() {

    }

    @Override
    public void updateUser() {

    }

    @Override
    public void findByUsername() {

    }
}
