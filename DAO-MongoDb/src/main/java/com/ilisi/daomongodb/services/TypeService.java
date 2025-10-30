package com.ilisi.daomongodb.services;


import com.ilisi.daomongodb.BO.Type;
import com.ilisi.daomongodb.dao.CategoryDao;
import com.ilisi.daomongodb.dao.TypeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TypeService {
    @Autowired
    private TypeDao typeDao;

    public Type saveType(Type type) {
        return typeDao.save(type);
    }

    public List<Type> getAllTypes() {
        return typeDao.findAll()
                .stream()
                .toList();
    }
}
