package com.sara.taller_app.infrastructure.adapters.in.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sara.taller_app.aplication.services.CompanyService;
import com.sara.taller_app.domain.model.Company;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/companies")
public class CompanyController {
    private CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    
    @GetMapping()
    public ResponseEntity<List<Company>> list() {
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getById(@PathVariable String nui) {
        return service.findById(nui)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody Company company, BindingResult result) {
        if (result.hasFieldErrors()) return validation(result);
        return ResponseEntity.ok(service.create(company));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@Valid @PathVariable String id, @RequestBody Company company, BindingResult result) {
       if (result.hasFieldErrors()) {
        return validation(result);
       }
        return service.update(id, company)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        Optional<Company> companyOptional = service.delete(id);
        if (companyOptional.isPresent()) return ResponseEntity.ok(companyOptional.orElseThrow());
        return ResponseEntity.notFound().build();
    }


    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err -> {
            errors.put(err.getField(), "El campo "+err.getField()+" "+err.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);
    }
    
}
