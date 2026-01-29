package com.sara.taller_app.aplication.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sara.taller_app.domain.model.CityOrMunicipality;
import com.sara.taller_app.domain.ports.CityOrMunicipalityRepositoryPort;

@Service
public class CityOrMunicipalityService {
    private final CityOrMunicipalityRepositoryPort repository;

    public CityOrMunicipalityService(CityOrMunicipalityRepositoryPort repository) {
        this.repository = repository;
    }

        public List<CityOrMunicipality> findAll() {
        return (List<CityOrMunicipality>) repository.findAll(); 
    }

    public Optional<CityOrMunicipality> findById(String id) {
        return repository.findById(id);
    }

    public CityOrMunicipality save(CityOrMunicipality cityOrMunicipality) {
        return repository.save(cityOrMunicipality);
    }

    public CityOrMunicipality create(CityOrMunicipality cityOrMunicipality) {
        return repository.save(cityOrMunicipality);
    }

    public List<CityOrMunicipality> list() {
        return repository.findAll();
    }

    
    public Optional<CityOrMunicipality> update(String id, CityOrMunicipality cityOrMunicipality) {
        return repository.findById(id)
            .map(existing -> {
                CityOrMunicipality updated = new CityOrMunicipality(
                    existing.getId(),
                    cityOrMunicipality.getName(),
                    cityOrMunicipality.getStateregId(),
                    cityOrMunicipality.getCode()
                );
                return repository.save(updated);
            });

     }

    public Optional<CityOrMunicipality> delete(String id) {
        return repository.findById(id)
            .map(cityOrMunicipality -> {
                repository.deleteById(id);
                return cityOrMunicipality;
            });

    }

}
