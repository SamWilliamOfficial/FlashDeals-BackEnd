package com.ilisi.daomongodb.dao;
import com.ilisi.daomongodb.BO.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDao extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);
    Optional<User> findByIdentityCard(String identityCard);
    Optional<User> findByGoogleId(String googleId);
    // User findByEmail(String email);
}
