package com.ilisi.daomongodb.BO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Slf4j
@Document("businesses")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Business {
    @Id
    private String id;
    @Indexed(unique = true)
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
