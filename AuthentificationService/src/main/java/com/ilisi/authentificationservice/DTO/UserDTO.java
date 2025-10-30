package com.ilisi.authentificationservice.DTO;

import com.ilisi.authentificationservice.BO.GenderEnum;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UserDTO {
    private String id;
    private String fullName;
    private String email;
    private String profilePicture;
    private String birthDate;
    private GenderEnum gender;
    private String token;
    private String googleId;
    private String identityCard;
}
