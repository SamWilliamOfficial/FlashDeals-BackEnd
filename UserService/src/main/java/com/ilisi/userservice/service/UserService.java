package com.ilisi.userservice.service;

import com.ilisi.userservice.bo.Category;
import com.ilisi.userservice.bo.User;
import com.ilisi.userservice.dao.MongodbDao;
import com.ilisi.userservice.dto.CategoryDTO;
import com.ilisi.userservice.dto.UserDTO;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class UserService {

    private MongodbDao mongoDBDao;
    private CategoryService categoryService;

    private final String uploadDir = "UserService/Assets/userProfile";
    private final Path storageLocation = Paths.get(System.getProperty("user.dir"), uploadDir);

    private final String identityCardDir= "UserService/Assets/identityCard";
    private final Path storageLocationIdentityCard = Paths.get(System.getProperty("user.dir"), identityCardDir);


    public ResponseEntity<String> saveInterests(String userId, List<CategoryDTO> interests) {
        List<Category> interestsMapped = interests.stream()
                .map(categoryDTO -> categoryService.toCategory(categoryDTO) )
                .toList();
        return mongoDBDao.saveInterests(userId, interestsMapped);
    }

    public List<UserDTO> getAllUsers() {
        ResponseEntity<Iterable<User>> responseEntity = mongoDBDao.getAllUsers();
        Iterable<User> usersIterable = responseEntity.getBody();  // Get the Iterable<User> from the ResponseEntity
        if (usersIterable == null) {
            return Collections.emptyList();
        }
        return StreamSupport.stream(usersIterable.spliterator(), false)
                .map(this::fromUser)
                .collect(Collectors.toList());

    }

    public Optional<User> editUser(UserDTO userDTO)
    {
        return Optional.ofNullable(mongoDBDao.editUser(toUser(userDTO)).getBody());
    }

    public String saveIdentityCard(String userId, MultipartFile file) throws IOException {
        // Vérifier l'existence de l'utilisateur
        User user = mongoDBDao.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found id:" + userId));

        // Créer le dossier si nécessaire
        Files.createDirectories(storageLocationIdentityCard);

        // Extraire l'extension du fichier
        String originalFilename = file.getOriginalFilename();
        String fileExtension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }

        // Définir le nom de fichier unique pour l'utilisateur
        String userProfileUrl = "identityCard_" + userId + fileExtension;
        Path filePath = storageLocationIdentityCard.resolve(userProfileUrl);

        // Enregistrer le fichier localement
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Mettre à jour l'utilisateur avec le chemin de l'image
        user.setIdentityCard(userProfileUrl);
        mongoDBDao.convertToBusinessOwner(user); // Persister les modifications dans la base

        return userProfileUrl;
    }

    public String uploadProfilePicture(String userId, MultipartFile file) throws IOException {
        // Retrieve the user from the database
        User user = mongoDBDao.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        //ensure directory exists
        Files.createDirectories(storageLocation);

        try (Stream<Path> files = Files.list(storageLocation)) {
            files
                    .filter(path -> path.getFileName().toString().startsWith("profile_" + userId + "_"))
                    .forEach(existingFile -> {
                        try {
                            Files.delete(existingFile);
                        } catch (IOException e) {
                            System.err.println("Failed to delete old profile picture: " + existingFile);
                        }
                    });
        }

        //generate user profile url
        String originalFilename = file.getOriginalFilename();
        // Extract the file extension
        String fileExtension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        LocalDateTime now = LocalDateTime.now();
        // Format the timestamp
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = now.format(formatter);
        // Construct the user profile URL with only the file extension
        String userProfileUrl = "profile_" + userId + "_" + timestamp + fileExtension;
        Path filePath = storageLocation.resolve(userProfileUrl);

        //save file on server locally
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Update the user's profile picture URL in the database
        user.setProfilePicture(userProfileUrl);
        mongoDBDao.editUser(user);
        return userProfileUrl;
    }

    public byte[] getProfilePictureData(String userId) throws IOException {
        User user = mongoDBDao.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get the URL or file path of the stored image
        String imageUrl = user.getProfilePicture();
        System.out.println("image url : "+imageUrl);
        if (imageUrl == null || imageUrl.isEmpty()) {
            return null;
        }

        Path imagePath = storageLocation.resolve(imageUrl);

        if (!Files.exists(imagePath)) {
            return null;
        }

        return Files.readAllBytes(imagePath);
    }
    
    public UserDTO fromUser(User user){
        return UserDTO.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .profilePicture(user.getProfilePicture())
                .birthDate(user.getBirthDate())
                .identityCard(user.getIdentityCard())
                .gender(user.getGender())
                .build();
    }

    public User toUser(UserDTO userDTO){
        return User.builder()
                .id(userDTO.getId())
                .fullName(userDTO.getFullName())
                .email(userDTO.getEmail())
                .profilePicture(userDTO.getProfilePicture())
                .birthDate(userDTO.getBirthDate())
                .identityCard(userDTO.getIdentityCard())
                .gender(userDTO.getGender())
                .build();
    }

    public ResponseEntity<String> deleteUser(String email) {
        try {
            ResponseEntity<String> responseEntity = mongoDBDao.deleteUser(email);
            return responseEntity;
        } catch (FeignException.NotFound e) {
            // Gestion spécifique pour le cas 404
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            // Logger l'erreur pour le débogage
            System.err.println("Error deleting user: " + e.getMessage());
            return new ResponseEntity<>("An error occurred while deleting the user", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
