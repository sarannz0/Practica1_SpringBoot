package com.sara.taller_app.aplication.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sara.taller_app.domain.model.Company;
import com.sara.taller_app.domain.ports.CompanyRepositoryPort;

@Service
public class CompanyService {
    private final CompanyRepositoryPort repository;

    public CompanyService(CompanyRepositoryPort repository) {
        this.repository = repository;
    }
    
    
    public List<Company> findAll() {
        return (List<Company>) repository.findAll(); 
    }

    public Optional<Company> findById(String id) {
        return repository.findById(id);
    }

    public Company save(Company company) {
        return repository.save(company);
    }

    public Company create(Company company) {
        return repository.save(company);
    }

    public List<Company> list() {
        return repository.findAll();
    }

    //Nui o Id????????????
    public Optional<Company> update(String nui, Company company) {
        return repository.findById(nui)
            .map(existing -> {
                Company updated = new Company(
                    existing.getNui(),
                    company.getName(),
                    company.getCityId(),
                    company.getContact_name(),
                    company.getEmailcorp(),
                    company.getEmail_contact()
                );
                return repository.save(updated);
            });

     }

    public Optional<Company> delete(String nui) {
        return repository.findById(nui)
            .map(company -> {
                repository.deleteById(nui);
                return company;
            });

    }
}
