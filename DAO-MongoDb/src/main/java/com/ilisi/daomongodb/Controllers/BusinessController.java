package com.ilisi.daomongodb.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/businesses")
@AllArgsConstructor
public class BusinessController {
    /*private BusinessService businessService;

    @PostMapping("/create")
    public ResponseEntity<?> createBusiness(@RequestBody Business business) {
        try {
            // Tente de sauvegarder la nouvelle entreprise
            Business savedBusiness = businessService.saveBusiness(business);
            return new ResponseEntity<>(savedBusiness, HttpStatus.CREATED);
        } catch (BusinessAlreadyExistsException e) {
            // Gérer le cas où l'entreprise existe déjà
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT); // Return 409
        } catch (Exception e) {
            // Gérer les autres exceptions
            return new ResponseEntity<>("An error occurred while creating the business: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Endpoint to get all businesses
    @GetMapping("/getAll")
    public ResponseEntity<Iterable<Business>> getAllBusinesses() {
        Iterable<Business> businesses = businessService.getAllBusiness();
        return new ResponseEntity<>(businesses, HttpStatus.OK);
    }

    @PostMapping("/deleteById/{businessId}")
    public ResponseEntity<Void> deleteBusinessById(@PathVariable String businessId) {
            businessService.deleteBusinessById(businessId);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/getById/{id}")
    public ResponseEntity<Business> getBusinessById(@PathVariable String id) {
        Business business = businessService.getBusinessById(id);
        return new ResponseEntity<>(business, HttpStatus.OK);
    }

    @PostMapping("/editBusiness")
    public ResponseEntity<Business> editBusiness(@RequestBody Business newbusiness) {
        Optional<Business> oldBusiness = businessService.editBusiness(newbusiness);
        if (oldBusiness.isPresent()) {
            return new ResponseEntity<>(oldBusiness.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.CONFLICT);
    }
*/
}
