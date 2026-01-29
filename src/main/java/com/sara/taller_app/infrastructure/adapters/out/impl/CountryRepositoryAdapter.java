package com.sara.taller_app.infrastructure.adapters.out.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.sara.taller_app.domain.model.Country;
import com.sara.taller_app.domain.ports.CountryRepositoryPort;
import com.sara.taller_app.infrastructure.adapters.out.entities.CountryEntity;
import com.sara.taller_app.infrastructure.adapters.out.repositories.JpaCountryRepository;

@Repository
public class CountryRepositoryAdapter implements CountryRepositoryPort{
    
    private final JpaCountryRepository jpaRepository;

    public CountryRepositoryAdapter(JpaCountryRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public List<Country> findAll() {
        return jpaRepository.findAll()
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
    }

    @Override
    public Optional<Country> findById(String id) {
       return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Country save(Country country) {
        CountryEntity entity = toEntity(country);
        CountryEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
       
    }

    @Override
    public Optional<Country> update(String id, Country country) {
        return jpaRepository.findById(id)
        .map(entity -> {
            entity.setIsocode(country.getIsocode());
            entity.setName(country.getName());
            return toDomain(jpaRepository.save(entity));
        });
    }

    @Override
    public Optional<Country> deleteById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    private Country toDomain(CountryEntity entity) {
        Country country = new Country(entity.getId(), entity.getIsocode(), entity.getName());
        return country;
    }

    private CountryEntity toEntity(Country country) {
        CountryEntity entity = new CountryEntity();
        entity.setId(country.getId());
        entity.setIsocode(country.getIsocode());
        entity.setName(country.getName());
        return entity;
    }
    
}


