package com.sara.taller_app.domain.ports;

import java.util.List;
import java.util.Optional;

import com.sara.taller_app.domain.model.StateOrRegion;

public interface StateOrRegionRepositoryPort {
    List<StateOrRegion> findAll();
    Optional<StateOrRegion> findById(String id);
    StateOrRegion save(StateOrRegion stateOrRegion);
    Optional<StateOrRegion> update(String id, StateOrRegion stateOrRegion);
    Optional<StateOrRegion> deleteById(String id);
    
} 
