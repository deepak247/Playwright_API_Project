package com.api.models;

import java.util.List;

/**
 * POJO for the response body of GET /api/users?page=N
 * which returns pagination info plus a list of users.
 */
public class UserListResponse {

    private int page;
    private int per_page;
    private int total;
    private int total_pages;
    private List<User> data;

    public int getPage() {
        return page;
    }

    public int getPerPage() {
        return per_page;
    }

    public int getTotal() {
        return total;
    }

    public int getTotalPages() {
        return total_pages;
    }

    public List<User> getData() {
        return data;
    }
}
