package com.ilisi.userservice.dto;

import com.ilisi.userservice.bo.GenderEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserDTO {
    private String id;
    private String fullName;
    private String email;
    private String profilePicture;
    private String birthDate;
    private String identityCard;
    private GenderEnum gender;
    private List<CategoryDTO> interests = new ArrayList<>();
}
