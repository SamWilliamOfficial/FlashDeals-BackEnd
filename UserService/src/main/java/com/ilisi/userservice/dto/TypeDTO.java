package com.ilisi.userservice.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TypeDTO {
    private String id;
    private String name;
    private List<CategoryDTO> categories;
}
