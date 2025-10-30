package com.ilisi.businessservice.service;

import com.ilisi.businessservice.bo.Business;
import com.ilisi.businessservice.dao.BusinessDao;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BusinessService {

    private final BusinessDao businessDao;

    public ResponseEntity<Iterable<Business>> getAllBusiness() {
        return  businessDao.getAllBusinesses();
    }

    public ResponseEntity<Business> getBusinessById(String id) {
        return  businessDao.getBusinessById(id);
    }

    public ResponseEntity<?> createBusiness(Business business) {
        try {
            return businessDao.createBusiness(business);
        } catch (FeignException e) {
            if (e.status() == 409) {
                String errorMessage = "Conflict: Business already exists with name: " + business.getName();
                return ResponseEntity.status(HttpStatus.CONFLICT).body(errorMessage);
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while creating the business.");
        }
    }
    public ResponseEntity<?> editBusiness(Business business) {

       // return  businessDao.editBusiness(business);
        try {
            return businessDao.editBusiness(business);
        } catch (FeignException ex) {
            if (ex.status() == 409) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Conflit : Un business existe déjà avec ce nom.");
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while creating the business.");
        }
    }
    public ResponseEntity<Void> deleteBusiness(String id) {

        return  businessDao.deleteBusinessById(id);
    }
}
