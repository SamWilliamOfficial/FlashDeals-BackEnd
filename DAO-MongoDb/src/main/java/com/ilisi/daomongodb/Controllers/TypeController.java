package com.ilisi.daomongodb.Controllers;

import com.ilisi.daomongodb.BO.Type;
import com.ilisi.daomongodb.services.TypeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/types")
public class TypeController {
    @Autowired
    private TypeService typeService;

    @PostMapping("/save")
    public ResponseEntity<Type> saveType(@RequestBody Type type) {
        if(typeService.saveType(type)!= null) {
            return ResponseEntity.ok(type);
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping
    public List<Type> getAllTypes() {
        return typeService.getAllTypes();
    }
}
