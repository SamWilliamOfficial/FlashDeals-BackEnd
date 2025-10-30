package com.ilisi.daomongodb.dao;

import com.ilisi.daomongodb.BO.Type;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeDao extends MongoRepository<Type, String> {
}
