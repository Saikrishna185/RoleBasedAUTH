package com.sk.app.rolebasedauth.controllers;

import com.sk.app.rolebasedauth.dtos.UserDTO;
import com.sk.app.rolebasedauth.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user/api")
@RequiredArgsConstructor
public class UserController {
    private UserService userService;
    
    @GetMapping("/login")
    public Map<String, String> login(@RequestBody UserDTO userDTO) {
        String username = userDTO.getUsername();
        String password = userDTO.getPassword();
        
        String role = userService.getUserRole(username, password);
        String message = null;
        
        if(!(role.equals("invalid") || role.equals("incorrect"))) {
            if(role.equals("user")){
                message=userService.userResponse(username);
            }
            else if(role.equals("admin")){
                message=userService.adminResponse(username);
            }
        } else if (role.equals("invalid")) {
            message="Invalid username or password";
        } else if (role.equals("incorrect")) {
            message="User with "  + username + " and password are doesnt exist";
        }
        Map<String, String> response = new HashMap<>();
        response.put("message", message);
        return response;
    }
}
