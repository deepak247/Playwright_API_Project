package com.api.pages;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  THIS CLASS IS THE "PAGE OBJECT" IN API-TESTING TERMS.
 * ============================================================
 *
 * In UI automation, a Page Object represents one screen and exposes
 * methods like login(), clickSubmit(), etc. so tests never touch
 * raw selectors directly.
 *
 * In API automation there is no screen, so instead each class
 * represents one RESOURCE / ENDPOINT GROUP (here: "/users") and
 * exposes methods like getUserById(), createUser(), etc. so tests
 * never build raw HTTP requests directly.
 *
 * This is often called a "Service Object" or "API Object" - it is
 * the same design principle as POM, just applied to APIs instead
 * of web pages:
 *   - one class per resource
 *   - all request-building logic lives here
 *   - tests only call readable, intention-revealing methods
 */
public class UserApi {

    private final APIRequestContext request;
    private final Gson gson = new Gson();

    private static final String USERS_ENDPOINT = "users";

    public UserApi(APIRequestContext request) {
        this.request = request;
    }

    /** GET /api/users?page={page} - list users */
    public APIResponse getUsersList(int page) {
        return request.get(USERS_ENDPOINT + "?page=" + page);
    }

    /** GET /api/users/{id} - fetch a single user */
    public APIResponse getUserById(int id) {
        return request.get(USERS_ENDPOINT + "/" + id);
    }

    /** POST /api/users - create a new user */
    public APIResponse createUser(String name, String job) {
        Map<String, String> body = new HashMap<>();
        body.put("name", name);
        body.put("job", job);

        return request.post(
                USERS_ENDPOINT,
                RequestOptions.create().setData(gson.toJson(body))
        );
    }

    /** PUT /api/users/{id} - update an existing user */
    public APIResponse updateUser(int id, String name, String job) {
        Map<String, String> body = new HashMap<>();
        body.put("name", name);
        body.put("job", job);

        return request.put(
                USERS_ENDPOINT + "/" + id,
                RequestOptions.create().setData(gson.toJson(body))
        );
    }

    /** DELETE /api/users/{id} - delete a user */
    public APIResponse deleteUser(int id) {
        return request.delete(USERS_ENDPOINT + "/" + id);
    }
}
