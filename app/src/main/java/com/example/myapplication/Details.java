package com.example.myapplication;


import com.google.firebase.database.IgnoreExtraProperties;

@IgnoreExtraProperties
public class Details {
    public static String heading;
    private String name;
    private String email;
    private String phone;

    public Details() {
    }

    public Details(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
