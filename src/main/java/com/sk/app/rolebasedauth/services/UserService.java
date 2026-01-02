package com.sk.app.rolebasedauth.services;

import com.sk.app.rolebasedauth.entity.User;
import com.sk.app.rolebasedauth.repository.UserRepo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private UserRepo userRepo;
    
    public String userResponse(String name) {
        return "Hello " + name + " Welcome. Your Role is USER.";
    }
    
    public String adminResponse(String name) {
        return "Hello " + name + " Welcome. Your Role is ADMIN.";
    }
    
    public String getUserRole(String username, String password) {
        User checkUser = userRepo.findByUsername(username);
        if (checkUser != null) {
            if(checkUser.getPassword().equals(password)) {
                return checkUser.getRole();
            }
            else return "invalid";
        }
        return "incorrect";
    }
}
