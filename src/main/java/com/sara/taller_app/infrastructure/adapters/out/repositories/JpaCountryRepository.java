package com.sara.taller_app.infrastructure.adapters.out.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sara.taller_app.infrastructure.adapters.out.entities.CountryEntity;

public interface JpaCountryRepository extends JpaRepository<CountryEntity, String>{
    
}
