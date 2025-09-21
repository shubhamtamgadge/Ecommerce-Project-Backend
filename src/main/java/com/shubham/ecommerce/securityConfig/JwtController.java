package com.shubham.ecommerce.securityConfig;

import com.shubham.ecommerce.entity.User;
import com.shubham.ecommerce.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@CrossOrigin("*")
public class JwtController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/generate-token")
    public String generateToken(@RequestParam String email ,@RequestParam String password){
        System.out.println("here in generate token..");
        User user = userRepository.findByEmail(email);
        if(user == null) throw new UsernameNotFoundException("user not found");
        if(user.getPassword().equals(password)){
            System.out.println("token generated !!!");
            return  jwtUtil.generateToken(email);
        }

        return "invalid user";
    }

    @PostMapping("/validate-token")
    public String validate(@RequestParam String token){

        System.out.println(token);

        if(jwtUtil.validateToken(token)){
            return "token is valid";
        }
        else{
            System.out.println("token valid nhi aya");
        }

        return "invalid token";
    }


}
