package com.sara.taller_app.domain.model;

public class Company {
    private String nui;
    private String name;
    private String cityId;
    private String contact_name;
    private String emailcorp;
    private String email_contact;

    public Company() {
    }

    public Company(String nui, String name, String cityId, String contact_name, String emailcorp,
        String email_contact) {
        this.nui = nui;
        this.name = name;
        this.cityId = cityId;
        this.contact_name = contact_name;
        this.emailcorp = emailcorp;
        this.email_contact = email_contact;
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
