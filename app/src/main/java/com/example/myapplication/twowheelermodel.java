package com.example.myapplication;

public class twowheelermodel {
    String name, email, contact, address, country;

    public twowheelermodel(String name, String contact, String email, String address, String country) {
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
// Getters and setters (unchanged)
}
