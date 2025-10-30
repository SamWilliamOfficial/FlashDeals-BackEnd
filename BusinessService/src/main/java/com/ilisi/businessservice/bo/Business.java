package com.ilisi.businessservice.bo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Slf4j
public class Business {
    private String id;
    private String name;
    private String businessPicture;
    private String about;
    private String address;
    private String contactInfo;
    private List<String> socialLinks = new ArrayList<>();
    private String businessProof;
    private double longitude;
    private double latitude;
}

