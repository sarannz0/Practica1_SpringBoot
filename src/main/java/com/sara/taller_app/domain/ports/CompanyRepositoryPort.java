package com.sara.taller_app.domain.ports;

import java.util.List;
import java.util.Optional;

import com.sara.taller_app.domain.model.Company;

public interface CompanyRepositoryPort {
    List<Company> findAll();
    Optional<Company> findById(String id);
    Company save(Company company);
    Optional<Company> update(String id, Company company);
    Optional<Company> deleteById(String id);
}
