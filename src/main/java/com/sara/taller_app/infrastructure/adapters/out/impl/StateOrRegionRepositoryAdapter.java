package com.sara.taller_app.infrastructure.adapters.out.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.sara.taller_app.domain.model.StateOrRegion;
import com.sara.taller_app.domain.ports.StateOrRegionRepositoryPort;
import com.sara.taller_app.infrastructure.adapters.out.entities.StateOrRegionEntity;
import com.sara.taller_app.infrastructure.adapters.out.repositories.JpaStateOrRegionRepository;

@Repository
public class StateOrRegionRepositoryAdapter implements StateOrRegionRepositoryPort {
        private final JpaStateOrRegionRepository jpaRepository;

    public StateOrRegionRepositoryAdapter(JpaStateOrRegionRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public List<StateOrRegion> findAll() {
        return jpaRepository.findAll()
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
    }

    @Override
    public Optional<StateOrRegion> findById(String id) {
       return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public StateOrRegion save(StateOrRegion stateOrRegion) {
        StateOrRegionEntity entity = toEntity(stateOrRegion);
        StateOrRegionEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
       
    }

    @Override
    public Optional<StateOrRegion> update(String id, StateOrRegion stateOrRegion) {
        return jpaRepository.findById(id)
        .map(entity -> {
            entity.setName(stateOrRegion.getName());
            entity.setCountryId(stateOrRegion.getCountryId());
            entity.setCode(stateOrRegion.getCode());
            return toDomain(jpaRepository.save(entity));
        });
    }

    @Override
    public Optional<StateOrRegion> deleteById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    private StateOrRegion toDomain(StateOrRegionEntity entity) {
        StateOrRegion stateOrRegion = new StateOrRegion(entity.getId(), entity.getName(), entity.getCountryId(), entity.getCode());
        return stateOrRegion;
    }

    private StateOrRegionEntity toEntity(StateOrRegion stateOrRegion) {
        StateOrRegionEntity entity = new StateOrRegionEntity();
        entity.setId(stateOrRegion.getId());
        entity.setName(stateOrRegion.getName());
        entity.setCountryId(stateOrRegion.getCountryId());
        entity.setCode(stateOrRegion.getCode());
        return entity;
    }
    
}
