package com.ilisi.daomongodb.dao;

import com.ilisi.daomongodb.BO.Business;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusinessDao extends MongoRepository<Business, String> {
    Business save(Business business);
    void deleteById(String id);
    Business findByName(String name);
   // Optional<Business> findByName(String name); // Change to Optional
    void deleteByName(String name);
    boolean existsById(String id);
    boolean existsByName(String name);

}
