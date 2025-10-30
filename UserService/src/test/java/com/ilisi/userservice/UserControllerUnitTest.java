package com.ilisi.userservice;

import com.ilisi.userservice.bo.GenderEnum;
import com.ilisi.userservice.bo.User;
import com.ilisi.userservice.controller.UserController;
import com.ilisi.userservice.dto.CategoryDTO;
import com.ilisi.userservice.dto.UserDTO;
import com.ilisi.userservice.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.http.MediaType.APPLICATION_JSON;

public class UserControllerUnitTest {

    private MockMvc mockMvc; //pour simuler des requêtes HTTP et vérifier les réponses du contrôleur
    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private UserDTO userDTO;
    private List<CategoryDTO> interests;

    @BeforeEach
    void setUp() {
        /**
         * initialise les objets annotés avec @Mock dans la classe de test.
         * Cela garantit que toutes les instances simulées (mock) sont correctement initialisées avant chaque test.
         */
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();

        userDTO = UserDTO.builder()
                .id("id1")
                .email("junit@gmail.com")
                .fullName("Junit")
                .gender(GenderEnum.male)
                .birthDate("1999-05-10")
                .build();

        interests = new ArrayList<>();
        interests.add(CategoryDTO.builder().id("cat1").name("Drinks").build());
        interests.add(CategoryDTO.builder().id("cat2").name("Food").build());
    }

    @Test
    void testSaveInterests() throws Exception {

        // Simuler le comportement de userService.saveInterests
        when(userService.saveInterests(eq(userDTO.getId()), any(List.class)))
                .thenReturn(ResponseEntity.ok("Interests saved successfully"));

        // Convertir l'objet en JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String interestsJson = objectMapper.writeValueAsString(interests);

        // Effectuer une requête POST et vérifier la réponse
        mockMvc.perform(post("/api/users/saveInterests/{userId}", userDTO.getId())
                        .contentType(APPLICATION_JSON)
                        .content(interestsJson))
                .andExpect(status().isOk())
                .andExpect(content().string("Interests saved successfully"));
    }

    @Test
    void testEditUser() throws Exception {
        UserDTO editedUserDTO = UserDTO.builder()
                .id("id1")
                .email("junit@gmail.com")
                .fullName("JunitEdited")
                .gender(GenderEnum.male)
                .birthDate("2001-01-01")
                .build();

        User editedUser = User.builder()
                .id("id1")
                .email("junit@gmail.com")
                .fullName("JunitEdited")
                .gender(GenderEnum.male)
                .birthDate("2001-01-01")
                .build();

        when(userService.toUser(any(UserDTO.class)))
                .thenReturn(editedUser);
        when(userService.fromUser(any(User.class)))
                .thenReturn(editedUserDTO);
        when(userService.editUser(any(UserDTO.class)))
                .thenReturn(Optional.of(editedUser));


        // Convertir l'objet en JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String userDTOJson = objectMapper.writeValueAsString(editedUserDTO);

        // Effectuer une requête PUT et vérifier la réponse
        mockMvc.perform(put("/api/users/editUser")
                        .contentType(APPLICATION_JSON)
                        .content(userDTOJson))
                .andExpect(status().isOk())
                .andExpect(content().json(userDTOJson));
    }

    @Test
    void testControllerDeleteUser_Success() throws Exception {
        String email = "test@example.com";
        when(userService.deleteUser(email)).thenReturn(new ResponseEntity<>("User deleted successfully", HttpStatus.OK));

        mockMvc.perform(delete("/api/users/deleteUserByEmail/{email}", email))
                .andExpect(status().isOk())
                .andExpect(content().string("User deleted successfully"));
    }

    @Test
    void testControllerDeleteUser_UserNotFound() throws Exception {
        String email = "notfound@example.com";
        when(userService.deleteUser(email)).thenReturn(new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND));

        mockMvc.perform(delete("/api/users/deleteUserByEmail/{email}", email))
                .andExpect(status().isNotFound())
                .andExpect(content().string("User not found"));
    }

    @Test
    void testControllerDeleteUser_FeignClientError() throws Exception {
        String email = "clienterror@example.com";
        when(userService.deleteUser(email)).thenReturn(new ResponseEntity<>("An error occurred while deleting the user", HttpStatus.INTERNAL_SERVER_ERROR));

        mockMvc.perform(delete("/api/users/deleteUserByEmail/{email}", email))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("An error occurred while deleting the user"));
    }

    @Test
    void testControllerDeleteUser_OtherException() throws Exception {
        String email = "error@example.com";
        when(userService.deleteUser(email)).thenReturn(new ResponseEntity<>("An error occurred while deleting the user", HttpStatus.INTERNAL_SERVER_ERROR));

        mockMvc.perform(delete("/api/users/deleteUserByEmail/{email}", email))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("An error occurred while deleting the user"));
    }

}
