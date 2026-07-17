package com.api.models;

/**
 * POJO for the response body returned by POST /api/users (user creation).
 */
public class CreateUserResponse {

    private String name;
    private String job;
    private String id;
    private String createdAt;

    public String getName() {
        return name;
    }

    public String getJob() {
        return job;
    }

    public String getId() {
        return id;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
