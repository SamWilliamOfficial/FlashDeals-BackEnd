package com.ilisi.authentificationservice.BO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    private String id;
    private String fullName;
    private String email;
    private String password;
    private String profilePicture;
    private String birthDate;
    private GenderEnum gender;
    private String googleId;
    private String identityCard;
}
