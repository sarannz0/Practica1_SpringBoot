package com.sara.taller_app.infrastructure.adapters.out.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.sara.taller_app.domain.model.CityOrMunicipality;
import com.sara.taller_app.domain.ports.CityOrMunicipalityRepositoryPort;
import com.sara.taller_app.infrastructure.adapters.out.entities.CityOrMunicipalityEntity;
import com.sara.taller_app.infrastructure.adapters.out.repositories.JpaCityOrMunicipalityRepository;

@Repository
public class CityOrMunicipalityRepositoryAdapter implements CityOrMunicipalityRepositoryPort{
    private final JpaCityOrMunicipalityRepository jpaRepository;

    public CityOrMunicipalityRepositoryAdapter(JpaCityOrMunicipalityRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<CityOrMunicipality> findAll() {
        return jpaRepository.findAll()
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
    }

    @Override
    public Optional<CityOrMunicipality> deleteById(String id) {
       
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }


    @Override
    public Optional<CityOrMunicipality> findById(String id) {
    
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public CityOrMunicipality save(CityOrMunicipality cityOrMunicipality) {
       
        CityOrMunicipalityEntity entity = toEntity(cityOrMunicipality);
        CityOrMunicipalityEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<CityOrMunicipality> update(String id, CityOrMunicipality cityOrMunicipality) {
             return jpaRepository.findById(id)
            .map(entity -> {
            entity.setName(cityOrMunicipality.getName());
            entity.setStateregld(cityOrMunicipality.getStateregId());
            entity.setCode(cityOrMunicipality.getCode());
            return toDomain(jpaRepository.save(entity));
        });
    }

    
    private CityOrMunicipality toDomain(CityOrMunicipalityEntity entity) {
        CityOrMunicipality cityOrMunicipality = new CityOrMunicipality(entity.getId(), entity.getName(), entity.getStateregld(), entity.getCode());
        return cityOrMunicipality;
    }

    private CityOrMunicipalityEntity toEntity(CityOrMunicipality cityOrMunicipality) {
        CityOrMunicipalityEntity entity = new CityOrMunicipalityEntity();
        entity.setId(cityOrMunicipality.getId());
        entity.setName(cityOrMunicipality.getName());
        entity.setStateregld(cityOrMunicipality.getStateregId());
        entity.setCode(cityOrMunicipality.getCode());
        return entity;
    }
    
}
