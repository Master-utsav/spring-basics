package org.utsav.web.aoplearning.dto;

import org.utsav.web.aoplearning.enums.Role;

import java.time.LocalDateTime;

public record UserDTO(
        Integer id,
        String userName,
        String password,
        String email,
        Role role,
        LocalDateTime createdAt
) {
    public UserDTO {
        if (role == null) {
            role = Role.USER;
        }
    }

    public UserDTO(){
        this(
                null,
                null,
                null,
                null,
                null,
                null
        );
    }
}
