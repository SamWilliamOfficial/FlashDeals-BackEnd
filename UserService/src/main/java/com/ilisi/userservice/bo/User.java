package com.ilisi.userservice.bo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private String id;
    private String fullName;
    private String email;
    private String password;
    private String profilePicture;
    private String birthDate;
    private String identityCard;
    private GenderEnum gender;
    private List<Category> interests = new ArrayList<>();
}
