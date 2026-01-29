package com.sara.taller_app.aplication.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sara.taller_app.domain.model.Country;
import com.sara.taller_app.domain.ports.CountryRepositoryPort;

@Service
public class CountryService {
    private final CountryRepositoryPort repository;
    public CountryService(CountryRepositoryPort repository) {
        this.repository = repository;
    }

    public List<Country> findAll() {
        return (List<Country>) repository.findAll(); 
    }

    public Optional<Country> findById(String id) {
        return repository.findById(id);
    }

    public Country save(Country country) {
        return repository.save(country);
    }

    public Country create(Country country) {
        return repository.save(country);
    }

    public List<Country> list() {
        return repository.findAll();
    }

    
    public Optional<Country> update(String id, Country country) {
        return repository.findById(id)
            .map(existing -> {
                Country updated = new Country(
                    existing.getId(),
                    country.getIsocode(),
                    country.getName()
                );
                return repository.save(updated);
            });

     }

    public Optional<Country> delete(String id) {
        return repository.findById(id)
            .map(country -> {
                repository.deleteById(id);
                return country;
            });

    }

}
