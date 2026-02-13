package com.bank.userService.Interface;

import com.bank.userService.dto.RegUserDTO;
import com.bank.userService.dto.UserDTO;

public interface UserService {
    UserDTO registerUser(RegUserDTO userDTO);
    UserDTO findByUsername(String userName);
    UserDTO updateUser(UserDTO userDTO);
    String deleteUser(Long id);

}
