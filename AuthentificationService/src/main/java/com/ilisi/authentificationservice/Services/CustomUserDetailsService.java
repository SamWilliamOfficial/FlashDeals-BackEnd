package com.ilisi.authentificationservice.Services;

import com.ilisi.authentificationservice.BO.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private DaoMongoClient daoMongoClient;  // Assuming you have a UserRepository
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User _user = daoMongoClient.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return new org.springframework.security.core.userdetails.User(
                _user.getEmail(),
                _user.getPassword(),
                new ArrayList<>()
        );
    }
}

