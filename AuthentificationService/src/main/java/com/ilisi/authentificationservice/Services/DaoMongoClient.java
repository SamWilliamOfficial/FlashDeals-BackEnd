package com.ilisi.authentificationservice.Services;

import com.ilisi.authentificationservice.BO.LoginRequest;
import com.ilisi.authentificationservice.BO.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Repository
@FeignClient(name = "daomongoservice")
public interface DaoMongoClient {
    @GetMapping("/api/users/getUserByEmail/{email}") // Assuming you have this route in the MongoDb DAO service
    Optional<User> findByEmail(@PathVariable String email);

    @PostMapping("/api/users/signup") // Assuming you have this route in the MongoDb DAO service
    User saveUser(@RequestBody User _user);

    @GetMapping("/api/users/findByUsername/{username}") // Assuming you have this route in the MongoDb DAO service
    Optional<User> findByUsername(@PathVariable String username);

    @GetMapping("/api/users/getAllUsers")
    ResponseEntity<Iterable<User>> getAllUsers() ;

    @PostMapping ("/api/users/verify")
    String verify2(@RequestBody LoginRequest loginRequest) ;

    @GetMapping("/api/users/getUserByGoogleId/{googleId}")
    Optional<User> getUserByGoogleId(@PathVariable String googleId);
}
