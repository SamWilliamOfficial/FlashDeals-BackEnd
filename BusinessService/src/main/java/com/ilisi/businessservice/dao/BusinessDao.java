package com.ilisi.businessservice.dao;

import com.ilisi.businessservice.bo.Business;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
@FeignClient(name = "daomongoservice")
public interface BusinessDao {
    @PostMapping("/api/businesses/create")
    ResponseEntity<?> createBusiness(@RequestBody Business business);

    @GetMapping("/api/businesses/getAll")
    ResponseEntity<Iterable<Business>> getAllBusinesses();

    @PostMapping("/api/businesses/deleteById/{businessId}")
    ResponseEntity<Void> deleteBusinessById(@PathVariable String businessId);

    @PostMapping("/api/businesses/getById/{id}")
    ResponseEntity<Business> getBusinessById(@PathVariable String id);

    @PostMapping("/api/businesses/editBusiness")
    ResponseEntity<?> editBusiness(@RequestBody Business business);

}
