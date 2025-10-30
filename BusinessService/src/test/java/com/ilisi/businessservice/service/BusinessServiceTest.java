package com.ilisi.businessservice.service;

import com.ilisi.businessservice.bo.Business;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.testcontainers.junit.jupiter.Testcontainers;
import com.ilisi.businessservice.bo.Business;
import com.ilisi.businessservice.dao.BusinessDao;
import com.ilisi.businessservice.service.BusinessService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

//@SpringBootTest
//@Testcontainers
//@Profile("test")
public class BusinessServiceTest {

//    @Container
//    static MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:latest");
//
//    @DynamicPropertySource
//    static void setProperties(DynamicPropertyRegistry registry) {
//        registry.add("spring.data.mongodb.uri", mongoDBContainer::getReplicaSetUrl);
//    }
//
//    @Autowired
//    private BusinessService businessService;
//
//    @Autowired
//    private BusinessDao businessDao;
//
//    @BeforeEach
//    void setUp() {
//        businessDao.deleteAll();
//    }
//
//    @Test
//    public void testCreateBusiness() {
//        Business business = new Business();
//        business.setName("Service Business");
//
//        ResponseEntity<?> response = businessService.createBusiness(business);
//
//        assertEquals(HttpStatus.CREATED, response.getStatusCode());
//    }
//
//    @Test
//    public void testGetAllBusiness() {
//        Business business1 = new Business("1", "Business1", null, null, null, null, null, null, 0, 0);
//        Business business2 = new Business("2", "Business2", null, null, null, null, null, null, 1, 1);
//        businessDao.saveAll(Arrays.asList(business1, business2));
//
//        ResponseEntity<Iterable<Business>> response = businessService.getAllBusiness();
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertNotNull(response.getBody());
//    }
//
//    @Test
//    public void testEditBusinessConflict() {
//        Business business = new Business();
//        business.setName("Conflicting Business");
//        businessDao.save(business);
//
//        business.setId("existingId"); // ID to create conflict scenario
//
//        ResponseEntity<?> response = businessService.editBusiness(business);
//
//        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
//        assertEquals("Conflict: Business already exists with name: Conflicting Business", response.getBody());
//    }

}
