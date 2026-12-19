package org.utsav.web.aoplearning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.utsav.web.aoplearning.dao.IUserDAO;
import org.utsav.web.aoplearning.dto.UserDTO;
import org.utsav.web.aoplearning.dto.UserLoginDTO;
import org.utsav.web.aoplearning.entity.User;

@Service
public class UserService implements IUserService{

    @Autowired
    IUserDAO userDAO;


    @Override
    public void createUser(UserDTO userDTO) {
        userDAO.createUser(toEntity(userDTO));
    }

    @Override
    public UserDTO validateUser(UserLoginDTO userLoginDTO) {
        User user = userDAO.validateUser(
                userLoginDTO.userNameOrEmail(),
                userLoginDTO.password()
        );
        return toDTO(user);
    }

    @Override
    public void deleteUser(int id) {
        userDAO.deleteUser(id);
    }

    @Override
    public void updateUser(int id, UserDTO userDTO) {
        userDAO.updateUser(id, toEntity(userDTO));
    }

    @Override
    public UserDTO getUser(int id) {
        return toDTO(userDAO.getUser(id));
    }

    private User toEntity(UserDTO dto) {
        User user = new User();
        user.setUserName(dto.userName());
        user.setPassword(dto.password());
        user.setEmail(dto.email());
        if (dto.role() != null) {
            user.setRole(dto.role());
        }
        return user;
    }

    private UserDTO toDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getUserName(),
                null,
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
