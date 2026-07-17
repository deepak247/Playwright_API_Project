package com.api.models;

/**
 * POJO for the response body returned by PUT /api/users/{id} (user update).
 */
public class UpdateUserResponse {

    private String name;
    private String job;
    private String updatedAt;

    public String getName() {
        return name;
    }

    public String getJob() {
        return job;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }
}
