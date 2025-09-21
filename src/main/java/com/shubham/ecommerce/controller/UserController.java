package com.shubham.ecommerce.controller;

import com.shubham.ecommerce.entity.User;
import com.shubham.ecommerce.securityConfig.JwtUtil;
import com.shubham.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user)
    {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userService.registerUser(user);
    }


    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user)
    {
//        return userService.loginUser(user.getEmail(),user.getPassword());
        User returnedUser = userService.loginUser(user.getEmail(),user.getPassword());

        if(returnedUser != null){
            String token = jwtUtil.generateToken(returnedUser.getEmail());
            System.out.println("login and token generated ");
            System.out.println("token --> " + token);
            return ResponseEntity.ok().body(token);
        }
        System.out.println("user not found ");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }

    @GetMapping
    public List<User> getAllUsers()
    {
        return userService.getAllUsers();
    }
}