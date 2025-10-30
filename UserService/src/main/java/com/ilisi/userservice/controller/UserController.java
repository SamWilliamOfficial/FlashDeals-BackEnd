package com.ilisi.userservice.controller;

import com.ilisi.userservice.bo.User;
import com.ilisi.userservice.dto.CategoryDTO;
import com.ilisi.userservice.dto.UserDTO;
import com.ilisi.userservice.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/saveInterests/{userId}")
    public ResponseEntity<String> saveInterests(@PathVariable String userId,@RequestBody List<CategoryDTO> interests) {
        return userService.saveInterests(userId, interests);
    }

    @GetMapping()
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/editUser")
    public ResponseEntity<UserDTO> editUser(@RequestBody UserDTO userDTO) {
        Optional<User> updatedUser = userService.editUser(userDTO);
        if(updatedUser.isPresent()) {
            return ResponseEntity.ok(userService.fromUser(updatedUser.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/profile-picture/save/{userId}")
    public ResponseEntity<String> saveUserPicture(
            @PathVariable String userId,
            @RequestParam("file") MultipartFile file){

        System.out.println("Received request to upload file for user: " + userId);
        System.out.println("File name: " + file.getOriginalFilename());
        System.out.println("File size: " + file.getSize());
        System.out.println("Content Type: " + file.getContentType());

        if (file.isEmpty()) {
            System.out.println("File is empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is empty");
        }

        if (!file.getContentType().startsWith("image/")) {
            System.out.println("Invalid file type: " + file.getContentType());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid file type: " + file.getContentType());
        }

        try {
            //store the picture
            String imageUrl = userService.uploadProfilePicture(userId,file);
            return ResponseEntity.ok(imageUrl);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload image: " + e.getMessage());
        }
    }

    @GetMapping("/profile-picture/get/{userId}")
    public ResponseEntity<byte[]> getProfilePicture(@PathVariable String userId) {
        try {
            // Get the binary data of the image
            byte[] imageData = userService.getProfilePictureData(userId);

            // Check if the image data exists
            if (imageData != null) {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.IMAGE_JPEG);
                return new ResponseEntity<>(imageData, headers, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     *
     * @param userId
     * @param file
     * This method save a business identity card related to user. Used to upgrade
     * from Normal User account to Business Owner Accoutn
     */
    @PostMapping("/saveIdentityCard/{userId}")
    public ResponseEntity<String> saveIdentityCard(
            @PathVariable String userId,
            @RequestParam("file") MultipartFile file) {

        System.out.println("Received request to upload file for user: " + userId);
        System.out.println("File name: " + file.getOriginalFilename());
        System.out.println("File size: " + file.getSize());
        System.out.println("Content Type: " + file.getContentType());

        if (file.isEmpty()) {
            System.out.println("File is empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is empty");
        }

        if (!file.getContentType().startsWith("image/")) {
            System.out.println("Invalid file type: " + file.getContentType());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid file type: " + file.getContentType());
        }

        try {
            // Déléguer au service pour sauvegarder l'image
            String imageUrl = userService.saveIdentityCard(userId, file);
            return ResponseEntity.ok(imageUrl);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload image: " + e.getMessage());
        }
    }

    @DeleteMapping("/deleteUserByEmail/{email}")
    public ResponseEntity<String> deleteUser(@PathVariable String email) {
        return userService.deleteUser(email);
    }


}
