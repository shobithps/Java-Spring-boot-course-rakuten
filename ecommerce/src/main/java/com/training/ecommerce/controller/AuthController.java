package com.training.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.training.ecommerce.security.AuthRequest;
import com.training.ecommerce.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest request){
        
        if("admin".equals(request.getUsername()) && "admin123".equals(request.getPassword())){
          String token =  JwtUtil.generateToken(request.getUsername());
          return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(401).body("Invalid Credentials");
    }
}