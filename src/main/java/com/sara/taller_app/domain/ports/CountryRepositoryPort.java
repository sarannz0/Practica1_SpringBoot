package com.sara.taller_app.domain.ports;

import java.util.List;
import java.util.Optional;

import com.sara.taller_app.domain.model.Country;

public interface CountryRepositoryPort {
    List<Country> findAll();
    Optional<Country> findById(String id);
    Country save(Country country);
    Optional<Country> update(String id, Country country);
    Optional<Country> deleteById(String id);
}
