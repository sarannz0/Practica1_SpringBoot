package com.sara.taller_app.infrastructure.adapters.out.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.sara.taller_app.domain.model.Company;
import com.sara.taller_app.domain.ports.CompanyRepositoryPort;
import com.sara.taller_app.infrastructure.adapters.out.entities.CompanyEntity;
import com.sara.taller_app.infrastructure.adapters.out.repositories.JpaCompanyRepository;

@Repository

public class CompanyRepositoryAdapter implements CompanyRepositoryPort {
    private final JpaCompanyRepository jpaRepository;
    
    public CompanyRepositoryAdapter(JpaCompanyRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Company> deleteById(String id) {
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<Company> findAll() {
        return jpaRepository.findAll()
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
    }

    @Override
    public Optional<Company> findById(String id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Company save(Company company) {
        CompanyEntity entity = toEntity(company);
        CompanyEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Company> update(String nui, Company company) {
           return jpaRepository.findById(nui)
            .map(entity -> {
            entity.setName(company.getName());
            entity.setCityId(company.getCityId());
            entity.setContact_name(company.getContact_name());
            entity.setEmailcorp(company.getEmailcorp());
            entity.setEmail_contact(company.getEmail_contact());
            return toDomain(jpaRepository.save(entity));
        });
    }
    
    private Company toDomain(CompanyEntity entity) {
        Company company = new Company(entity.getNui(), entity.getName(), entity.getCityId(), entity.getContact_name(), entity.getEmailcorp(), entity.getEmail_contact());
        return company;
    }

    private CompanyEntity toEntity(Company company) {
        CompanyEntity entity = new CompanyEntity();
        entity.setNui(company.getNui());
        entity.setName(company.getName());
        entity.setCityId(company.getCityId());
        entity.setContact_name(company.getContact_name());
        entity.setEmailcorp(company.getEmailcorp());
        entity.setEmail_contact(company.getEmail_contact());
        return entity;
    }
}
