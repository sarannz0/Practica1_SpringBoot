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

import com.sara.taller_app.aplication.services.CityOrMunicipalityService;
import com.sara.taller_app.domain.model.CityOrMunicipality;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/citiesormunicipalities")
public class CityOrMunicipalityController {
    private CityOrMunicipalityService service;

    public CityOrMunicipalityController(CityOrMunicipalityService service) {
        this.service = service;
    }
    
    @GetMapping()
    public ResponseEntity<List<CityOrMunicipality>> list() {
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CityOrMunicipality> getById(@PathVariable String id) {
        return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody CityOrMunicipality cityOrMunicipality, BindingResult result) {
        if (result.hasFieldErrors()) return validation(result);
        return ResponseEntity.ok(service.create(cityOrMunicipality));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@Valid @PathVariable String id, @RequestBody CityOrMunicipality cityOrMunicipality, BindingResult result) {
       if (result.hasFieldErrors()) {
        return validation(result);
       }
        return service.update(id, cityOrMunicipality)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        Optional<CityOrMunicipality> cityOrMunicipalityOptional = service.delete(id);
        if (cityOrMunicipalityOptional.isPresent()) return ResponseEntity.ok(cityOrMunicipalityOptional.orElseThrow());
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
