package com.ilisi.authentificationservice.Controller;

import com.ilisi.authentificationservice.BO.Auth0Request;
import com.ilisi.authentificationservice.BO.LoginRequest;
import com.ilisi.authentificationservice.BO.User;
import com.ilisi.authentificationservice.DTO.UserDTO;
import com.ilisi.authentificationservice.Services.AuthentificationService;
import com.ilisi.authentificationservice.Services.OtpService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthentificationService authentificationService;
    @Autowired
    private OtpService otpService;
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Authenticate the user
            UserDTO user = authentificationService.authenticate(loginRequest);
            log.info("Authenticating user: {}", loginRequest.getEmail());
            return ResponseEntity.ok(user);
        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(404).body(null); //invalid email
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body(null); //invalid password
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body(null); //generic authentication failure
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            if(authentificationService.emailExists(user.getEmail())) {
                return ResponseEntity.status(409).body(null);
            }
            User newUser = authentificationService.saveUser(user);
            return ResponseEntity.ok(newUser);
        } catch (RuntimeException e) {
            log.error("Registration failed: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/verify")
    public String findUser(@RequestBody LoginRequest loginRequest) {
        return "Hello";
    }

    @GetMapping("/validateToken")
    public String validateToken(@RequestParam("token") String token) {
        authentificationService.validateToken(token);
        return "Token is valid";
    }

    @PostMapping("/send-otp")
    public void sendOtp(@RequestParam String email) throws MessagingException {
        String otp = otpService.generateAndStoreOtp(email); // Générer et stocker l'OTP
        otpService.sendOtpEmail(email, otp);
        otpService.SaveOtpforUser(email, otp);// Envoyer l'OTP par email
    }

    // Endpoint pour valider l'OTP
    @PostMapping("/validate-otp")
    public boolean validateOtp(@RequestParam String email, @RequestParam String otp)
    {
        String storedotp=otpService.getOtpForUser(email);
        return otp.equals(storedotp);
    }

    @PostMapping("/update-password")
    public ResponseEntity<?> updatePassword(@RequestBody LoginRequest loginRequest) {
        try {
            User userUpdated = authentificationService.updatePassword(loginRequest);
            return ResponseEntity.ok(userUpdated);
        } catch (AuthenticationException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/authenticateWithGoogle")
    public ResponseEntity<UserDTO> authenticateWithGoogle(@RequestBody Auth0Request auth0Request) {
        return ResponseEntity.ok(authentificationService.authenticateWithGoogle(auth0Request));
    }
}