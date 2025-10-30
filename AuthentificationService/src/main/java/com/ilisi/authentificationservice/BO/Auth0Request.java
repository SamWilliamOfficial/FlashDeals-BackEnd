package com.ilisi.authentificationservice.BO;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Auth0Request {
    private String sub;
    private String name;
    private String given_name;
    private String family_name;
    private String picture;
    private String email;
    private boolean email_verified;

    public Auth0Request(String googleId, String email, String fullName, String profilePicture) {
        this.setSub(googleId);
        this.setEmail(email);
        this.setName(fullName);
        this.setPicture(profilePicture);
    }
}
