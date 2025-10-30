package com.ilisi.authentificationservice.Controller;

import com.ilisi.authentificationservice.Services.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/protected")
public class testController {

    @Autowired
    private JwtService jwtService;
    @GetMapping("/test")
    public ResponseEntity<String> getProtectedData(@RequestHeader("Authorization") String token) {
        // Extract and validate the token here
        try {
            // Extract the token from the Authorization header
            String Token = token.substring(7); // Remove "Bearer "

            // Validate the token
            jwtService.validateToken(Token);

            // If validation passes, return the protected data
            return ResponseEntity.ok("This is protected data!");
        } catch (Exception e) {
            // If validation fails, return 403 Forbidden
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Invalid or expired token");
        }
    }
}
