package org.utsav.web.aoplearning.controller;


import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.*;
import org.utsav.web.aoplearning.dto.ApiResponse;
import org.utsav.web.aoplearning.entity.User;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public RequestEntity<ApiResponse<User>> authLoginPostMapper(@RequestParam String nameOrEmail, @RequestParam String password){

    }
}
