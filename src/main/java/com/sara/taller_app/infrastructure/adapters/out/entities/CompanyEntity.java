package com.sara.taller_app.infrastructure.adapters.out.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="companies")
public class CompanyEntity {
    @Id
    private String nui;

    @NotEmpty
    @Size(min=5, max=80)
    private String name;

    @NotEmpty
    @Size(min=1, max=6)
    private String cityId;

    @NotEmpty
    @Size(min=7, max=80)
    private String contact_name;

    @NotEmpty
    @Size(min=8, max=100)
    private String emailcorp;

    @NotEmpty
    @Size(min=8, max=100)
    private String email_contact;

    public CompanyEntity() {
    }

    public String getNui() {
        return nui;
    }

    public void setNui(String nui) {
        this.nui = nui;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCityId() {
        return cityId;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    public String getContact_name() {
        return contact_name;
    }

    public void setContact_name(String contact_name) {
        this.contact_name = contact_name;
    }

    public String getEmailcorp() {
        return emailcorp;
    }

    public void setEmailcorp(String emailcorp) {
        this.emailcorp = emailcorp;
    }

    public String getEmail_contact() {
        return email_contact;
    }

    public void setEmail_contact(String email_contact) {
        this.email_contact = email_contact;
    }
    
}
