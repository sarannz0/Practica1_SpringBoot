package com.sara.taller_app.domain.model;

public class StateOrRegion {
    
    private String id;
    private String name;
    private String countryId;
    private String code;
    
    public StateOrRegion(String id, String name, String countryId, String code) {
        this.id = id;
        this.name = name;
        this.countryId = countryId;
        this.code = code;
    }

    public StateOrRegion() {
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
