package com.sara.taller_app.aplication.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sara.taller_app.domain.model.StateOrRegion;
import com.sara.taller_app.domain.ports.StateOrRegionRepositoryPort;

@Service
public class StateOrRegionService {
    private final StateOrRegionRepositoryPort repository;

    public StateOrRegionService(StateOrRegionRepositoryPort repository) {
        this.repository = repository;
    }

    public List<StateOrRegion> findAll() {
        return (List<StateOrRegion>) repository.findAll();
    }

    public Optional<StateOrRegion> findById(String id) {
        return repository.findById(id);
    }

    public StateOrRegion save(StateOrRegion stateOrRegion) {
        return repository.save(stateOrRegion);
    }

    public StateOrRegion create(StateOrRegion stateOrRegion) {
        return repository.save(stateOrRegion);
    }

    public List<StateOrRegion> list() {
        return repository.findAll();
    }

    public Optional<StateOrRegion> update(String id, StateOrRegion stateOrRegion) {
        return repository.findById(id)
            .map(existing -> {
            StateOrRegion updated = new StateOrRegion(
                existing.getId(),
                stateOrRegion.getName(),
                stateOrRegion.getCountryId(),
                stateOrRegion.getCode()
            );
            return repository.save(updated);
        });
     }

      public Optional<StateOrRegion> delete(String id) {
        return repository.findById(id)
            .map(stateOrRegion -> {
                repository.deleteById(id);
                return stateOrRegion;
            });

    }

}
