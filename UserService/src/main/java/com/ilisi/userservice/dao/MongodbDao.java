package com.ilisi.userservice.dao;

import com.ilisi.userservice.bo.Category;
import com.ilisi.userservice.bo.Type;
import com.ilisi.userservice.bo.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Repository
@FeignClient(name = "daomongoservice")
public interface MongodbDao {
    @GetMapping("/api/users/getUserByEmail/{email}") // Assuming you have this route in the MongoDb DAO service
    Optional<User> findByEmail(@PathVariable String email);

    @PostMapping("/api/users/saveInterests/{userId}") // Assuming you have this route in the MongoDb DAO service
    ResponseEntity<String>  saveInterests(@PathVariable("userId") String userId, @RequestBody List<Category> interests);

    @PutMapping("/api/users/editUser")
    ResponseEntity<User> editUser(@RequestBody User user);

    @DeleteMapping("/api/users/deleteAllUsers")
    HttpStatus deleteAllUsers();

    @PostMapping("/api/users/signup")
    ResponseEntity<User> signup(@RequestBody User user);

    @GetMapping("/api/users/findById/{id}")
    Optional<User> findById(@PathVariable String id);

    @GetMapping("/api/users")
    ResponseEntity<Iterable<User>> getAllUsers();

    @PutMapping("/api/users/convertUserToBusinessOwner")
    ResponseEntity<User> convertToBusinessOwner(@RequestBody User user);

    @GetMapping("/api/types")
    List<Type> getAllTypes();

    @GetMapping("/api/categories/{typeId}")
    List<Category> getCategoriesByTypeId(@PathVariable String typeId);

    @PostMapping("/api/users/signup")
    User saveUser(@RequestBody User _user);

    @PostMapping("/api/categories/save/{typeId}")
    ResponseEntity<Category> saveCategory(@RequestBody Category category, @PathVariable String typeId);

    @PostMapping("/api/types/save")
    ResponseEntity<Type> saveType(@RequestBody Type type);

    @DeleteMapping("/api/users/deleteUser/{email}")
    ResponseEntity<String> deleteUser(@PathVariable String email);

}
