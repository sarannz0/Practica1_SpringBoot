package com.sara.taller_app.infrastructure.adapters.out.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sara.taller_app.infrastructure.adapters.out.entities.CityOrMunicipalityEntity;

public interface JpaCityOrMunicipalityRepository extends JpaRepository<CityOrMunicipalityEntity, String>{
    
}
