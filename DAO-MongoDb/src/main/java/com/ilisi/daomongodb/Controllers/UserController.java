package com.ilisi.daomongodb.Controllers;


import com.ilisi.daomongodb.BO.Category;
import com.ilisi.daomongodb.BO.User;
import com.ilisi.daomongodb.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private final UserService userService;

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody User user) {
        User savedUser = userService.saveUser(user);
        if(savedUser != null) {
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
    }

    @GetMapping()
    public ResponseEntity<Iterable<User>> getAllUsers() {
        Iterable<User> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/getUserByEmail/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @DeleteMapping("/deleteUser/{email}")
    public ResponseEntity<String> deleteUser(@PathVariable String email) {

        boolean deleted = userService.deleteUser(email);
        if (deleted) {
            return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/saveInterests/{userId}")
    public ResponseEntity<String> saveInterests(@PathVariable String userId, @RequestBody List<Category> interests) {
        boolean deleted = userService.saveInterests(userId, interests);
        if (deleted) {
            return new ResponseEntity<>("User interests saved successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/deleteAllUsers")
    public HttpStatus deleteAllUsers(){
        userService.deleteAllUsers();
        return HttpStatus.OK;
    }

    @GetMapping("/findById/{id}")
    public Optional<User> findById( @PathVariable String id) {
        return userService.getUserById(id);
    }

    @PutMapping("/editUser")
    public ResponseEntity<User> editUser(@RequestBody User user) {
        Optional<User> editedUser = userService.editUser(user);
        if (editedUser.isPresent()) {
            return new ResponseEntity<>(editedUser.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/convertUserToBusinessOwner")
    public ResponseEntity<User> convertToBusinessOwner(@RequestBody User user) {
        Optional<User> businessOwnerUser = userService.convertToBusinessOwner(user);
        if (businessOwnerUser.isPresent()) {
            return new ResponseEntity<>(businessOwnerUser.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/getUserByGoogleId/{googleId}")
    public ResponseEntity<User> getUserByGoogleId(@PathVariable String googleId) {
        log.info("Recherche de l'utilisateur avec Google ID : {}", googleId);
        Optional<User> user = userService.getUserByGoogleId(googleId);
        return user.map(value -> {
            log.info("Utilisateur trouvé : {}", value);
            return new ResponseEntity<>(value, HttpStatus.OK);
        }).orElseGet(() -> {
            log.warn("Utilisateur non trouvé pour Google ID : {}", googleId);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        });
    }
}

