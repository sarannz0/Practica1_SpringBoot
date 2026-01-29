package com.sara.taller_app.infrastructure.adapters.out.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sara.taller_app.infrastructure.adapters.out.entities.StateOrRegionEntity;

public interface JpaStateOrRegionRepository extends JpaRepository<StateOrRegionEntity, String>{
    
} 
