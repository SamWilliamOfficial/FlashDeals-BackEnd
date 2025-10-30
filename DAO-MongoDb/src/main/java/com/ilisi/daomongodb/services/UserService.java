package com.ilisi.daomongodb.services;


import com.ilisi.daomongodb.BO.Category;
import com.ilisi.daomongodb.BO.User;
import com.ilisi.daomongodb.dao.CategoryDao;
import com.ilisi.daomongodb.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserDao userDao;
    @Autowired
    private CategoryDao categoryDao;


    public User saveUser(User user) {
        // Vous pouvez ajouter de la logique avant d'enregistrer, par exemple valider l'utilisateur.
        return userDao.save(user);
    }

    public User getUserByEmail(String email) {
        Optional<User> user = userDao.findByEmail(email);
        if(user.isPresent()) {
            return user.get();
        }
        return null;
    }

    public Iterable<User> getAllUsers() {
        return userDao.findAll();
    }

    public Optional<User> getUserById(String id) {
        return userDao.findById(id);
    }

    public boolean deleteUser(String email){
        Optional<User> user = userDao.findByEmail(email);
        if(user.isPresent()) {
            User u = user.get();
            userDao.delete(u);
            return true;
        }
        return false;
    }

    public boolean saveInterests(String userId, List<Category> interests) {
        Optional<User> user = userDao.findById(userId);
        if(user.isPresent()){
            User u = user.get();
            u.getInterests().clear();

            List<String> categoryIds = interests.stream()
                    .map(Category::getId)
                    .collect(Collectors.toList());
            List<Category> categoriesToSet = categoryDao.findAllById(categoryIds);
            u.setInterests(categoriesToSet);
            userDao.save(u);
            return true;
        }
        return false;
    }

    public void deleteAllUsers(){
        userDao.deleteAll();
    }

    public Optional<User> convertToBusinessOwner(User user) {
        if(user != null){
            Optional<User> foundUser = userDao.findById(user.getId());
            if(foundUser.isPresent()) {
                User u = foundUser.get();
                u.setIdentityCard(user.getIdentityCard());
                return Optional.of(userDao.save(u));
            }
            return Optional.empty();
        }
        return Optional.empty();
    }

    public Optional<User> editUser(User newUser){
        if(newUser != null){
            Optional<User> foundUser = userDao.findById(newUser.getId());
            if(foundUser.isPresent()){
                User oldUser = foundUser.get();
                //oldUser.setEmail(newUser.getEmail() != null ? newUser.getEmail() : oldUser.getEmail());
                oldUser.setFullName(newUser.getFullName());
                oldUser.setGender(newUser.getGender());
                oldUser.setBirthDate(newUser.getBirthDate());
                oldUser.setProfilePicture(newUser.getProfilePicture());
                return Optional.of(userDao.save(oldUser));
            }
            return Optional.empty();
        }
        return Optional.empty();
    }

    public Optional<User> getUserByGoogleId(String googleId) {
        return userDao.findByGoogleId(googleId); // assuming findByGoogleId exists in your repository
    }

}
