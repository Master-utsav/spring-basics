package org.utsav.web.aoplearning.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.utsav.web.aoplearning.entity.User;
import org.utsav.web.aoplearning.repository.IUserRepository;

public class UserDAO implements IUserDAO{

    @Autowired
    IUserRepository userRepository;

    @Override
    public User getUserById(int id) {
        return null;
    }

    @Override
    public User addUser(User user) {
        return null;
    }

    @Override
    public User getUserByNameOrEmail(String nameOrEmail) {
        return null;
    }

    @Override
    public void deleteUser(int id) {

    }

    @Override
    public User updateUser(int id, User user) {
        return null;
    }
}
