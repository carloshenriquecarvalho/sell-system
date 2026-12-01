package com.carlos.web.controller;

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
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> newUser(@RequestBody UserRequestDTO request){
        if (Objects.equals(request.name(), "") | Objects.equals(request.email(), "") | Objects.equals(request.password(), "")){
            return ResponseEntity.ok(new UserResponseDTO(-100L, "none"));
        }

        User existingUser = this.userService.findByEmail(request.email());
        if (existingUser != null) {
            return ResponseEntity.ok(new UserResponseDTO(existingUser.getId(), existingUser.getEmail()));
        }

        User user = userService.createNewUser(request.name(), request.email(), request.password());

        return ResponseEntity.ok(new UserResponseDTO(user.getId(), user.getEmail()));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getUser(){
        List<User> userList = this.userService.findAll();
        List<UserResponseDTO> responseList = userList.stream().map(n -> new UserResponseDTO(n.getId(), n.getEmail())).toList();

        return ResponseEntity.ok(responseList);
    }
}
