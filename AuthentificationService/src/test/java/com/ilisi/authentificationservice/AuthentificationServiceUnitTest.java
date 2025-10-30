package com.ilisi.authentificationservice;

import com.ilisi.authentificationservice.BO.LoginRequest;
import com.ilisi.authentificationservice.BO.User;
import com.ilisi.authentificationservice.DTO.UserDTO;
import com.ilisi.authentificationservice.Services.AuthentificationService;
import com.ilisi.authentificationservice.Services.DaoMongoClient;
import com.ilisi.authentificationservice.Services.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;

import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthentificationServiceUnitTest {

    @Mock
    private DaoMongoClient daoMongoClient;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private JwtService jwtService;
    @Mock
    private Authentication authentication;
    @InjectMocks
    private AuthentificationService authentificationService;

    @Test
    public void testAuthenticateSuccess(){
        LoginRequest loginRequest =  LoginRequest.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();
        User user = User.builder()
                .email("test@gmail.com")
                .password(passwordEncoder.encode("test123"))
                .build();
        when(daoMongoClient.findByEmail(loginRequest.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())).thenReturn(true);
        when(authentication.isAuthenticated()).thenReturn(true);

        when(authentication.getName()).thenReturn(user.getEmail());

        when(authenticationManager.authenticate(any())).thenReturn(authentication);

        when(jwtService.generateToken("test@gmail.com")).thenReturn("jwt-token");

        UserDTO userDTO = authentificationService.authenticate(loginRequest);

        assertNotNull(userDTO);
        assertEquals(user.getEmail(), userDTO.getEmail());
        assertEquals("jwt-token", userDTO.getToken());
    }

    @Test
    public void testAuthenticateUserNotFound() {
        // Préparation des données de test
        LoginRequest loginRequest = LoginRequest.builder()
                .email("test@gmail.com")
                .password("password123")
                .build();

        when(daoMongoClient.findByEmail(loginRequest.getEmail())).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> {
            authentificationService.authenticate(loginRequest);
        });
    }

    @Test
    public void testAuthenticateInvalidCredentials() {
        // Préparation des données de test
        LoginRequest loginRequest =  LoginRequest.builder()
                .email("test@gmail.com")
                .password("password123")
                .build();
        User user =  User.builder()
                .email("test@gmail.com")
                .password(passwordEncoder.encode("test123"))
                .build();

        when(daoMongoClient.findByEmail(loginRequest.getEmail())).thenReturn(Optional.of(user));

        assertThrows(BadCredentialsException.class, () -> {
            authentificationService.authenticate(loginRequest);
        });
    }



    @Test
    public void testPasswordUserIsUpdated(){
        LoginRequest loginRequest = LoginRequest.builder()
                .email("junit@gmail.com")
                .password("987654321")
                .build();
        User user = User.builder()
                .email("junit@gmail.com")
                .password(passwordEncoder.encode("123456789"))
                .build();
        when(daoMongoClient.findByEmail("junit@gmail.com")).thenReturn(Optional.of(user));
        when(daoMongoClient.saveUser(any(User.class))).thenReturn(user);
        when(passwordEncoder.encode(loginRequest.getPassword())).thenReturn("encodedPassword");

        User userUpdated = authentificationService.updatePassword(loginRequest);

        assertNotNull(userUpdated);
        assertEquals("encodedPassword", userUpdated.getPassword());
        verify(daoMongoClient).saveUser(userUpdated);
    }

    @Test
    public void testUpdatePasswordUserNotFound() {
        LoginRequest loginRequest =  LoginRequest.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        when(daoMongoClient.findByEmail(loginRequest.getEmail())).thenReturn(Optional.empty());

        User updatedUser = authentificationService.updatePassword(loginRequest);

        assertNull(updatedUser);
    }

}
