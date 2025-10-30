package com.ilisi.daomongodb.dao;

import com.ilisi.daomongodb.BO.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryDao extends MongoRepository<Category, String> {
    List<Category> findAllById(Iterable<String> ids);
    List<Category> findByTypeId(String typeId);
}
