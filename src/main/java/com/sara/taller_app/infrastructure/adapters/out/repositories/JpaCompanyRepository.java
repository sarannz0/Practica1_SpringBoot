package com.sara.taller_app.infrastructure.adapters.out.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sara.taller_app.infrastructure.adapters.out.entities.CompanyEntity;

public interface JpaCompanyRepository extends JpaRepository<CompanyEntity, String> {
    
}
