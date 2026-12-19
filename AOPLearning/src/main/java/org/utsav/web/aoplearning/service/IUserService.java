package org.utsav.web.aoplearning.service;

import org.utsav.web.aoplearning.dto.UserDTO;
import org.utsav.web.aoplearning.dto.UserLoginDTO;

public interface IUserService {
     void createUser(UserDTO userDTO);
     UserDTO validateUser(UserLoginDTO userLoginDTO);
     void deleteUser(int id);
     void updateUser(int id, UserDTO userDTO);
     UserDTO getUser(int id);
}
