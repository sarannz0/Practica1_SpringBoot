package com.sara.taller_app.domain.ports;

import java.util.List;
import java.util.Optional;

import com.sara.taller_app.domain.model.CityOrMunicipality;

public interface CityOrMunicipalityRepositoryPort {
    List<CityOrMunicipality> findAll();
    Optional<CityOrMunicipality> findById(String id);
    CityOrMunicipality save(CityOrMunicipality cityOrMunicipality);
    Optional<CityOrMunicipality> update(String id, CityOrMunicipality cityOrMunicipality);
    Optional<CityOrMunicipality> deleteById(String id);

}
