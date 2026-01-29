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

import com.sara.taller_app.aplication.services.StateOrRegionService;

import com.sara.taller_app.domain.model.StateOrRegion;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/stateorregions")
public class StateOrRegionController {
     private StateOrRegionService service;

    public StateOrRegionController(StateOrRegionService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<StateOrRegion>> list() {
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StateOrRegion> getById(@PathVariable String id) {
        return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody StateOrRegion stateOrRegion, BindingResult result) {
        if (result.hasFieldErrors()) return validation(result);
        return ResponseEntity.ok(service.create(stateOrRegion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@Valid @PathVariable String id, @RequestBody StateOrRegion stateOrRegion, BindingResult result) {
       if (result.hasFieldErrors()) {
        return validation(result);
       }
        return service.update(id, stateOrRegion)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        Optional<StateOrRegion> stateOrRegionOptional = service.delete(id);
        if (stateOrRegionOptional.isPresent()) return ResponseEntity.ok(stateOrRegionOptional.orElseThrow());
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
