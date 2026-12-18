package org.utsav.web.aoplearning.dao;

import org.utsav.web.aoplearning.entity.User;

public interface IUserDAO {
     User getUserById(int id);
     User addUser(User user);
     User getUserByNameOrEmail(String nameOrEmail);
     void deleteUser(int id);
     User updateUser(int id, User user);
}
