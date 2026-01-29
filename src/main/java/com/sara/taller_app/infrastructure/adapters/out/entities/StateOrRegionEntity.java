package com.sara.taller_app.infrastructure.adapters.out.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="stateorregions")
public class StateOrRegionEntity {
    @Id
    private String id;

    @NotEmpty
    @Size(min=4, max=60)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "countryId")
    private String countryId;

    @NotEmpty
    @Size(min=1, max=2)
    private String code;

    public StateOrRegionEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
