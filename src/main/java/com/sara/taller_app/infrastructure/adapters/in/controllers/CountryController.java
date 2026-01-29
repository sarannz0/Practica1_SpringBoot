package com.sara.taller_app.infrastructure.adapters.in.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

import com.sara.taller_app.aplication.services.CountryService;
import com.sara.taller_app.domain.model.Country;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/countries")
public class CountryController{
    private CountryService service;

    public CountryController(CountryService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Country>> list() {
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Country> getById(@PathVariable String id) {
        return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody Country country, BindingResult result) {
        if (result.hasFieldErrors()) return validation(result);
        return ResponseEntity.ok(service.create(country));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@Valid @PathVariable String id, @RequestBody Country country, BindingResult result) {
       if (result.hasFieldErrors()) {
        return validation(result);
       }
        return service.update(id, country)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        Optional<Country> countryOptional = service.delete(id);
        if (countryOptional.isPresent()) return ResponseEntity.ok(countryOptional.orElseThrow());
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
