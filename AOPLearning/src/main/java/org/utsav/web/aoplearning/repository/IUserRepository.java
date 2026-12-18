package org.utsav.web.aoplearning.repository;

import org.springframework.data.repository.CrudRepository;
import org.utsav.web.aoplearning.entity.User;

public interface IUserRepository extends CrudRepository<User, Integer> {
}
