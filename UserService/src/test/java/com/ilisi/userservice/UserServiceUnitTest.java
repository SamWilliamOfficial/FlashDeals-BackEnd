package com.ilisi.userservice;

import com.ilisi.userservice.bo.Category;
import com.ilisi.userservice.bo.GenderEnum;
import com.ilisi.userservice.bo.User;
import com.ilisi.userservice.dao.MongodbDao;
import com.ilisi.userservice.dto.CategoryDTO;
import com.ilisi.userservice.dto.UserDTO;
import com.ilisi.userservice.service.CategoryService;
import com.ilisi.userservice.service.UserService;
import feign.FeignException;
import feign.Request;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class UserServiceUnitTest {
    @Mock
    private MongodbDao mongodbDao;
    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private UserService userService;

    private User user;
    private List<Category> categories;

    @BeforeEach
    void setUp() {
        /**
         * initialise les objets annotés avec @Mock dans la classe de test.
         * Cela garantit que toutes les instances simulées (mock) sont correctement initialisées avant chaque test.
         */
        MockitoAnnotations.openMocks(this);
        //user initialisation
        user = User.builder()
                .id("id1")
                .email("junit@gmail.com")
                .fullName("Junit")
                .gender(GenderEnum.male)
                .birthDate("1999-05-10")
                .build();

        //categories initialisation
        Category category1 = new Category();
        category1.setId("category1");
        category1.setName("Drinks");

        Category category2 = new Category();
        category2.setId("category2");
        category2.setName("Food");

        categories = List.of(category1, category2);
    }

    @Test
    void testSaveInterestsForUser(){
        // Simuler que l'utilisateur existe déjà dans la base de données
        when(mongodbDao.findById("id1")).thenReturn(Optional.of(user));

        // Simuler la conversion de CategoryDTO en Category
        when(categoryService.toCategory(any(CategoryDTO.class)))
                .thenReturn(Category.builder().id("category1").name("Drinks").build());

        // Simuler la méthode saveInterests pour qu'elle retourne un succès
        when(mongodbDao.saveInterests(any(String.class), any(List.class)))
                .thenReturn(ResponseEntity.ok("Interests saved successfully"));

        List<CategoryDTO> interests = new ArrayList<>();
        CategoryDTO categoryDTO1 = CategoryDTO.builder().id("category1").build();
        CategoryDTO categoryDTO2 = CategoryDTO.builder().id("category2").build();
        interests.add(categoryDTO1);
        interests.add(categoryDTO2);

        //tester save interests
        ResponseEntity<String> response = userService.saveInterests(user.getId(), interests);

        // Vérifications
        assertEquals("Interests saved successfully", response.getBody());
        assertEquals(200, response.getStatusCodeValue());

        // Vérifier que saveInterests a été appelée avec les bons arguments
        verify(mongodbDao).saveInterests(eq("id1"), any(List.class));
    }

    @Test
    void testEditUser() {
        UserDTO editedUser = UserDTO.builder()
                .id("id1")
                .email("junit@gmail.com")
                .fullName("JunitEdited")
                .gender(GenderEnum.male)
                .birthDate("2001-01-01")
                .build();
        User user = User.builder()
                .id("id1")
                .email("junit@gmail.com")
                .fullName("JunitEdited")
                .gender(GenderEnum.male)
                .birthDate("2001-01-01")
                .build();
        // Simuler le comportement de l'appel à mongoDBDao.editUser
        when(mongodbDao.editUser(any(User.class)))
                .thenReturn(ResponseEntity.ok(user));

        // Appeler la méthode à tester
        Optional<User> result = userService.editUser(editedUser);

        // Vérifier que le résultat est correct
        assertEquals(true,result.isPresent());
        assertEquals(editedUser.getEmail(),result.get().getEmail());
        assertEquals(editedUser.getFullName(),result.get().getFullName());
        assertEquals(editedUser.getGender(),result.get().getGender());
        assertEquals(editedUser.getBirthDate(),result.get().getBirthDate());
    }
    @Test
    void testDeleteUser_Success() {
        // Simule un succ s de suppression de l'utilisateur
        String email = "test@example.com";
        when(mongodbDao.deleteUser(email)).thenReturn(new ResponseEntity<>("User deleted successfully", HttpStatus.OK));

        ResponseEntity<String> response = userService.deleteUser(email);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("User deleted successfully", response.getBody());
    }

    @Test
    void testDeleteUser_UserNotFound() {
        String email = "notfound@example.com";

        // Cr er une requ te simul e pour l'exception
        Request request = Request.create(
                Request.HttpMethod.DELETE,
                "http://localhost/api/users/deleteUser/" + email,
                new HashMap<>(), // En-t tes si n cessaire
                null, // corps de la requ te (byte[]), peut  tre null si pas n cessaire
                StandardCharsets.UTF_8 // Charset, peut  tre UTF_8 ou autre selon vos besoins
        );

        // Simuler l'exception NotFound avec un statut 404
        when(mongodbDao.deleteUser(email)).thenThrow(new FeignException.NotFound("User not found", request, null, null));

        ResponseEntity<String> response = userService.deleteUser(email);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("User not found", response.getBody());
    }

    @Test
    void testDeleteUser_FeignClientError() {
        String email = "clienterror@example.com";

        // Cr er une requ te simul e pour l'exception
        Request request = Request.create(
                Request.HttpMethod.DELETE,
                "http://localhost/api/users/deleteUser/" + email,
                new HashMap<>(), // En-t tes si n cessaire
                null, // corps de la requ te (byte[]), peut  tre null si pas n cessaire
                StandardCharsets.UTF_8 // Charset, peut  tre UTF_8 ou autre selon vos besoins
        );

        // Simuler une exception de type InternalServerError
        when(mongodbDao.deleteUser(email)).thenThrow(new FeignException.InternalServerError("Internal server error", request, null, null));

        ResponseEntity<String> response = userService.deleteUser(email);

        // Assurez-vous que votre m thode renvoie bien ce message
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("An error occurred while deleting the user", response.getBody());
    }
    @Test
    void testDeleteUser_OtherException() {
        // Simule une exception inattendue
        String email = "error@example.com";
        doThrow(new RuntimeException("Unexpected error")).when(mongodbDao).deleteUser(email);

        ResponseEntity<String> response = userService.deleteUser(email);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("An error occurred while deleting the user", response.getBody());
    }


}
