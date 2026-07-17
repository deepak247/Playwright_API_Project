package com.api.models;

/**
 * POJO for the response body of GET /api/users/{id}
 * which wraps a single User inside a "data" field.
 */
public class SingleUserResponse {

    private User data;

    public User getData() {
        return data;
    }
}
