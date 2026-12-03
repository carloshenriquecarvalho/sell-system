package com.carlos.web.controller;

import com.carlos.web.dto.LoginRequestDTO;
import com.carlos.web.dto.UserRequestDTO;
import com.carlos.web.dto.UserResponseDTO;
import com.carlos.web.model.User;
import com.carlos.web.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> newUser(@RequestBody UserRequestDTO request){
        if (request.email().isEmpty() || request.name().isEmpty() || request.password().isEmpty()){
            throw new RuntimeException("Usuario ja existe");
        }

        User existingUser = this.userService.findByEmail(request.email());
        if (existingUser != null) {
            return ResponseEntity.ok(new UserResponseDTO(existingUser.getId(), existingUser.getEmail()));
        }

        User user = userService.createNewUser(request.name(), request.email(), request.password());

        return ResponseEntity.ok(new UserResponseDTO(user.getId(), user.getEmail()));
    }

    @PostMapping
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO request){
        if (request.email().isEmpty() || request.password().isEmpty()){
            throw new RuntimeException("Credenciais invalidas");
        }
        return ResponseEntity.ok(this.userService.login(request.email(), request.password()));
    }
}