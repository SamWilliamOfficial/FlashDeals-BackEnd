package com.ilisi.businessservice.controller;

import com.ilisi.businessservice.bo.Business;
import com.ilisi.businessservice.service.BusinessService;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/businesses")
@AllArgsConstructor
public class BusinessController {

    private final BusinessService businessService;

    @PostMapping("/create")
    public ResponseEntity<?> createBusiness(@RequestBody Business business) {
        return businessService.createBusiness(business);
    }

    @PostMapping("/edit")
    public ResponseEntity<?> editBusiness(@RequestBody Business business) {
        return businessService.editBusiness(business);
    }

    @PostMapping("/deleteById/{businessId}")
    public ResponseEntity<Void> deleteBusiness(@PathVariable String businessId) {
        return businessService.deleteBusiness(businessId);
    }

    @GetMapping("/getAll")
    public ResponseEntity<Iterable<Business>> getAllBusinesses() {
        return businessService.getAllBusiness();
    }

    @PostMapping("/getById/{businessId}")
    public ResponseEntity<Business> getBusinessById(@PathVariable String businessId) {
        return businessService.getBusinessById(businessId);
    }
}
