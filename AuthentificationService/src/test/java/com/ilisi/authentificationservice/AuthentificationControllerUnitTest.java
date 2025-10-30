package com.ilisi.authentificationservice;

import com.ilisi.authentificationservice.BO.LoginRequest;
import com.ilisi.authentificationservice.BO.User;
import com.ilisi.authentificationservice.Controller.AuthController;
import com.ilisi.authentificationservice.DTO.UserDTO;
import com.ilisi.authentificationservice.Services.AuthentificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.http.MediaType;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.fasterxml.jackson.databind.ObjectMapper;

public class AuthentificationControllerUnitTest {

    @Mock
    private AuthentificationService authentificationService;
    @InjectMocks
    private AuthController authController;
    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        /*
         * Cette ligne crée une instance de MockMvc, qui est un outil de test
         * fourni par Spring pour simuler des requêtes HTTP vers les contrôleurs
         * sans démarrer un serveur Web. Cela permet de tester les contrôleurs
         * de manière isolée.*/
        mockMvc = MockMvcBuilders.standaloneSetup(authController).build();
    }

    @Test
    public void testLoginSuccess() throws Exception {
        // Prepare test data
        LoginRequest loginRequest = LoginRequest.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        UserDTO userDTO = UserDTO.builder()
                .email("test@gmail.com")
                .build();

        when(authentificationService.authenticate(any())).thenReturn(userDTO);
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("test@gmail.com"));
    }

    @Test
    public void testLogin_UserNotFound() throws Exception {
        LoginRequest loginRequest = LoginRequest.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        when(authentificationService.authenticate(any())).thenThrow(new UsernameNotFoundException("User not found"));
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(loginRequest)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testLoginBadCredentials() throws Exception {
        LoginRequest loginRequest = LoginRequest.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        when(authentificationService.authenticate(any())).thenThrow(new BadCredentialsException("Invalid email or password"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(loginRequest)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void testRegisterUser_EmailExists() throws Exception {
        User user =  User.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        when(authentificationService.emailExists(user.getEmail())).thenReturn(true);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/auth/register")
                        .contentType("application/json")
                        .content("{\"email\":\"test@gmail.com\",\"password\":\"password\"}"))
                .andExpect(MockMvcResultMatchers.status().isConflict());
    }

    @Test
    public void testRegisterUser_Success() throws Exception {
        User user = User.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        when(authentificationService.emailExists(user.getEmail())).thenReturn(false);
        when(authentificationService.saveUser(any(User.class))).thenReturn(user);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/auth/register")
                        .contentType("application/json")
                        .content("{\"email\":\"test@gmail.com\",\"password\":\"password\"}"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("test@gmail.com"));
    }

    @Test
    public void testUpdatePassword_Success() throws Exception {
        LoginRequest loginRequest = LoginRequest.builder()
                .email("test@gmail.com")
                .password("test123")
                .build();

        when(authentificationService.updatePassword(loginRequest)).thenReturn(
                User.builder()
                        .email("test@gmail.com")
                        .password("test123")
                        .build()
        );

        mockMvc.perform(MockMvcRequestBuilders.post("/api/auth/update-password")
                        .contentType("application/json")
                        .content("{\"email\":\"test@gmail.com\",\"password\":\"test123\"}"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("test@gmail.com"));
    }

}
