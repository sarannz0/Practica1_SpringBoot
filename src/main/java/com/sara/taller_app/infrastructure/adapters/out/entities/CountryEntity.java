package com.sara.taller_app.infrastructure.adapters.out.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="countries")
public class CountryEntity {
    @Id
    private String id;

    @NotEmpty
    @Size(min=1, max=6)
    private String isocode;

    @NotEmpty
    @Size(min=4, max=60)
    private String name;

    public CountryEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsocode() {
        return isocode;
    }

    public void setIsocode(String isocode) {
        this.isocode = isocode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
