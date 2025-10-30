package com.ilisi.userservice.controller;

import com.ilisi.userservice.dto.TypeDTO;
import com.ilisi.userservice.service.TypeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/types")
@AllArgsConstructor
public class TypeController {
    private TypeService typeService;

    @GetMapping
    public List<TypeDTO> getAllTypes() {
        return typeService.getAllTypes();
    }
}
