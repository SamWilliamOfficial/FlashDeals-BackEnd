package com.ilisi.authentificationservice.Services;

import com.ilisi.authentificationservice.BO.Auth0Request;
import com.ilisi.authentificationservice.BO.LoginRequest;
import com.ilisi.authentificationservice.BO.User;
import com.ilisi.authentificationservice.DTO.UserDTO;
import feign.FeignException;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;


@Service
public class AuthentificationService {

    @Autowired
    private DaoMongoClient daoMongoClient;
    @Getter
    @Autowired
    public PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;

    public String generateToken(String email){
        return jwtService.generateToken(email);
    }

    public void validateToken(String token) {
        try {
            String email = jwtService.extractEmail(token);
            Optional<User> user = findByEmail(email);
            if (user.isPresent()) {
                jwtService.validateToken(token, email);
            }
        } catch (Exception e) {
        }
    }

   /* public User signup(User user) {
        return daoMongoClient.signup(user);
    }*/
    public Optional<User> findByEmail(String email){
        return daoMongoClient.findByEmail(email);
    }

    public User saveUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return daoMongoClient.saveUser(user);
    }
    public ResponseEntity<Iterable<User>> getAllUsers(){
        return daoMongoClient.getAllUsers();
    }


    public String verify1(LoginRequest loginRequest){
        return daoMongoClient.verify2(loginRequest);
    }

    // Method to verify the user and password
    public boolean verifyUser(LoginRequest loginRequest) {
        User _user = daoMongoClient.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + loginRequest.getEmail()));

        // Check if the password matches the encoded password in the database
        return passwordEncoder.matches(loginRequest.getPassword(), _user.getPassword());
    }

    // Method to authenticate the user
    public UserDTO authenticate(LoginRequest loginRequest) throws UsernameNotFoundException, BadCredentialsException{
        Optional<User> userOptional = findByEmail(loginRequest.getEmail());
        if(userOptional.isEmpty()){
            throw new UsernameNotFoundException("User not found: " + loginRequest.getEmail());
        }
        // Use the verifyUser method for password validation
        if (!verifyUser(loginRequest)) {
            throw new BadCredentialsException("Invalid email or password");
        }

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword())
        );

        if (!authentication.isAuthenticated()) {
            throw new BadCredentialsException("Invalid username or password");
        }

        User user = userOptional.get();
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .birthDate(user.getBirthDate())
                .fullName(user.getFullName())
                .gender(user.getGender())
                .token(jwtService.generateToken(authentication.getName()))
                .profilePicture(user.getProfilePicture())
                .identityCard(user.getIdentityCard())
                .build();
    }

    /*
    loginRequest contient :
        - email : l'unique email de l'utilisateur.
        - password : le nouveau password a changée
    * */
    public User updatePassword(LoginRequest loginRequest){
        User user = null;
        Optional<User> userOptional = daoMongoClient.findByEmail(loginRequest.getEmail());
        if(userOptional.isPresent()){
            user = userOptional.get();
            user.setPassword(passwordEncoder.encode(loginRequest.getPassword()));
            daoMongoClient.saveUser(user);
            return user;
        }
        else{
            return null;
        }
    }

    public boolean emailExists(String email) {
        Optional<User> user = daoMongoClient.findByEmail(email);
        return user.isPresent();
    }

    public UserDTO authenticateWithGoogle(Auth0Request auth0Request) {
        Optional<User> userOpt;
        try {
            userOpt = daoMongoClient.getUserByGoogleId(auth0Request.getSub());
        } catch (FeignException.NotFound e) {
            // Log l'absence de l'utilisateur et continuer pour l'enregistrer
            System.out.println("Utilisateur avec Google ID " + auth0Request.getSub() + " non trouvé. Enregistrement en cours.");
            userOpt = Optional.empty();
        } catch (Exception e) {
            // Gérer les autres exceptions Feign ou autres erreurs
            System.err.println("Erreur lors de la recherche de l'utilisateur : " + e.getMessage());
            throw e; // Rethrow ou gérer l'erreur comme vous le souhaitez
        }

        User user;
        if (userOpt.isPresent()) {
            user = userOpt.get();
        } else {
            user = User.builder()
                    .googleId(auth0Request.getSub())
                    .email(auth0Request.getEmail())
                    .fullName(auth0Request.getName())
                    .profilePicture(auth0Request.getPicture())
                    .build();
            user = daoMongoClient.saveUser(user);
        }

        System.out.println("Utilisateur authentifié ou créé : " + user);
        String token = jwtService.generateToken(user.getEmail());

        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .profilePicture(user.getProfilePicture())
                .birthDate(user.getBirthDate())
                .gender(user.getGender())
                .googleId(auth0Request.getSub())
                .token(token)
                .identityCard(null)
                .build();
    }

}

