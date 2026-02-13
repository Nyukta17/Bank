package com.bank.userService.implementation;

import com.bank.userService.Interface.UserService;
import com.bank.userService.dto.RegUserDTO;
import com.bank.userService.dto.UserDTO;
import com.bank.userService.modals.User;
import com.bank.userService.repositories.UserRepository;
import jakarta.transaction.Transactional;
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
    @Transactional
    public String deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if(user.getActive()){
            user.setActive(false);
            userRepository.save(user);
            return "user deleted";
        }
        else {
            return "user all ready deleted";
        }

    }

    @Override
    @Transactional
    public UserDTO registerUser(RegUserDTO regUserDTO) {
        if(userRepository.findByUsername(regUserDTO.getUsername()).isPresent()){
            throw new RuntimeException("User already exists!");
        }
        User newUser= copyAll(regUserDTO);
        newUser.setPasswordHash(passwordEncoder.encode(regUserDTO.getPassword()));
        User saveUser= userRepository.save(newUser);
        return UserDTO.convertToDto(saveUser);
    }

    @Override
    @Transactional
    public UserDTO  updateUser(UserDTO userDTO) {
        User user = userRepository.findById(userDTO.getId()).orElseThrow(()->new RuntimeException("user not found"));
        if(user.getActive()){

            user.setPhoneNumber(userDTO.getPhoneNumber());
            user.setEmail(userDTO.getEmail());
            return null; // <-
        }
        else {return null;}
    }

    @Override
    public UserDTO findByUsername(String userName) {
        return userRepository.findByUsername(userName)
                .map(UserDTO::convertToDto)
                .orElseThrow(()-> new RuntimeException("User: "+userName+" not found" ));
    }

    private User copyAll(RegUserDTO regUser){
        User user = new User();
        user.setUsername(regUser.getUsername());
        user.setFirstName(regUser.getFirstName());
        user.setLastName(regUser.getLastName());
        user.setPhoneNumber(regUser.getPhoneNumber());
        user.setDataOfBirth(regUser.getDateOfBirth());
        user.setEmail(regUser.getEmail());
        user.setActive(true);
        return user;
    }
}
