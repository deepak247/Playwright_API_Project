package com.api.models;

/**
 * POJO representing a single "user" object as returned by the reqres.in API.
 * Field names must match the JSON keys exactly, since Gson maps them by name.
 */
public class User {

    private int id;
    private String email;
    private String first_name;
    private String last_name;
    private String avatar;

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return first_name;
    }

    public String getLastName() {
        return last_name;
    }

    public String getAvatar() {
        return avatar;
    }
}
