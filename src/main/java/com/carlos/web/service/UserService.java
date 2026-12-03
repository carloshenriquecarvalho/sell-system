package com.carlos.web.service;

import com.carlos.web.config.Encrypting;
import com.carlos.web.config.Token;
import com.carlos.web.dto.UserRequestDTO;
import com.carlos.web.model.User;
import com.carlos.web.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final Encrypting encrypting;
    private final Token tokenService;

    public UserService(UserRepository userRepository, Encrypting encrypting, Token tokenService){
        this.userRepository = userRepository;
        this.encrypting = encrypting;
        this.tokenService = tokenService;
    }

    public User createNewUser(String name, String email, String password){

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(encrypting.encrypt(password));
        user.setIsActive(true);

        return userRepository.save(user);
    }

    public List<User> findAll(){
        return this.userRepository.findAll();
    }

    public User findByEmail(String email){
        return this.userRepository.findByEmail(email).orElseThrow();
    }

    public String login(String email, String password){
        User existingUser = this.userRepository.findByEmail(email).orElseThrow();
        if (!encrypting.verify(password, existingUser.getPassword())){
            throw new RuntimeException("Senha incorreta");
        } else {
            String token = tokenService.generateToken(existingUser.getEmail());
            existingUser.setToken(token);
            this.userRepository.save(existingUser);
            return existingUser.getToken();
        }
    }

}
