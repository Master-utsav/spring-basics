package org.utsav.web.aoplearning.dto;

public record UserLoginDTO(String userNameOrEmail, String password) {
    public UserLoginDTO(){
        this(
                null,
                null
        );
    }
}
