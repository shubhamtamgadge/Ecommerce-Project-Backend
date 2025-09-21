package com.shubham.ecommerce.securityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


//--------------------------------------JWT--------------------------------------------------
@Configuration
public class SecurityConfig{

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->auth
                        .requestMatchers("/products","/users/**","/api/payment/**","/orders/saveOrder").permitAll()
                        .anyRequest().authenticated());

        return http.build();

    }


}