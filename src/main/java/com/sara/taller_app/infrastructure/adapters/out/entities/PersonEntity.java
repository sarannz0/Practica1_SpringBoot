package com.sara.taller_app.infrastructure.adapters.out.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="persons")
public class PersonEntity {

    @Id
    private String id;

    @NotEmpty
    @Size(min=4, max=60)
    private String first_name;

    @NotEmpty
    @Size(min=4, max=60)
    private String last_name;

    @NotEmpty
    @Size(min=1, max=6)
    private String cityId;

    public PersonEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getCityId() {
        return cityId;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

}
