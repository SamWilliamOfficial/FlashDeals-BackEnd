package com.ilisi.daomongodb.services;


import com.ilisi.daomongodb.BO.Business;
import com.ilisi.daomongodb.dao.BusinessDao;
import com.ilisi.daomongodb.exceptions.business.BusinessAlreadyExistsException;
import com.ilisi.daomongodb.exceptions.business.BusinessNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class BusinessService {

    private BusinessDao businessDao;


    public Business saveBusiness(Business business){
        // Check if a business with the same name already exists
        if (businessDao.existsByName(business.getName())) {
            throw new BusinessAlreadyExistsException("Business already exists with name: " + business.getName());
        }
        return businessDao.save(business);
    }

    public void deleteBusiness(Business business){
        businessDao.delete(business);
    }

    public void deleteBusinessByName(String name){
        businessDao.deleteByName(name);
    }
    public void deleteBusinessById(String id) {
        if (!businessDao.existsById(id)) {
            throw new BusinessNotFoundException("Business not found with id: " + id);
        }
        businessDao.deleteById(id);
    }

    public Optional<Business> getBusinessByName(String name) {
        Business business = businessDao.findByName(name);
        return Optional.ofNullable(business);
    }

    public Business getBusinessById(String id) {
        return businessDao.findById(id)
                .orElseThrow(() -> new BusinessNotFoundException("Business not found with id: " + id));
    }

    public Iterable<Business> getAllBusiness(){
        return businessDao.findAll();
    }

    public Optional<Business> editBusiness(Business newBusiness) {
        if (newBusiness != null) {
            // Récupérer l'ancien Business par son ID
            Optional<Business> oldBusinessOptional = businessDao.findById(newBusiness.getId());

            if (oldBusinessOptional.isPresent()) {
                Business oldBusiness = oldBusinessOptional.get();

                // Vérifier si un autre business avec le même nom existe, en excluant le business actuel
                Business businessWithSameName = businessDao.findByName(newBusiness.getName());
                if (businessWithSameName != null && !businessWithSameName.getId().equals(newBusiness.getId())) {
                    // Lever une exception si un autre business avec le même nom est trouvé
                    throw new BusinessAlreadyExistsException("Business already exists with name: " + newBusiness.getName());
                }

                // Mettre à jour les champs du business existant avec les nouvelles valeurs
                oldBusiness.setName(newBusiness.getName());
                oldBusiness.setBusinessPicture(newBusiness.getBusinessPicture());
                oldBusiness.setAbout(newBusiness.getAbout());
                oldBusiness.setAddress(newBusiness.getAddress());
                oldBusiness.setContactInfo(newBusiness.getContactInfo());
                oldBusiness.setSocialLinks(newBusiness.getSocialLinks());
                oldBusiness.setBusinessProof(newBusiness.getBusinessProof());
                oldBusiness.setLongitude(newBusiness.getLongitude());
                oldBusiness.setLatitude(newBusiness.getLatitude());

                // Sauvegarder et retourner le business mis à jour
                return Optional.of(businessDao.save(oldBusiness));
            }
            // Lever une exception si le business à modifier n'est pas trouvé
            throw new BusinessNotFoundException("Business not found with id: " + newBusiness.getId());
        }

        // Retourner un Optional vide si le newBusiness est null
        return Optional.empty();
    }
}
