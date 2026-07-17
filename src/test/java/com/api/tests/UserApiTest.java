package com.api.tests;

import com.api.base.BaseTest;
import com.api.models.CreateUserResponse;
import com.api.models.SingleUserResponse;
import com.api.models.UpdateUserResponse;
import com.api.models.UserListResponse;
import com.google.gson.Gson;
import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class - notice it never builds a URL, header, or JSON body itself.
 * It only:
 *   1) calls a method on the UserApi page object,
 *   2) parses the response into a model,
 *   3) asserts on the result.
 * That separation of concerns is the whole point of applying POM here.
 */
public class UserApiTest extends BaseTest {

    private final Gson gson = new Gson();

    @Test(description = "GET list of users returns 200 and a non-empty list")
    public void testGetUsersList() {
        APIResponse response = userApi.getUsersList(2);

        // --- DEBUG LOGGING: shows exactly what came back ---
        // Remove once tests are passing reliably.
        System.out.println("[DEBUG] Request URL : " + response.url());
        System.out.println("[DEBUG] Status code : " + response.status());
        System.out.println("[DEBUG] Response body: " + response.text());

        Assert.assertEquals(response.status(), 200, "Expected HTTP 200 for user list");

        UserListResponse body = gson.fromJson(response.text(), UserListResponse.class);

        Assert.assertEquals(body.getPage(), 2, "Page number should match requested page");
        Assert.assertFalse(body.getData().isEmpty(), "User list should not be empty");
    }

//    @Test(description = "GET single user by id returns 200 and correct user")
//    public void testGetSingleUser() {
//        int userId = 2;
//        APIResponse response = userApi.getUserById(userId);
//
//        Assert.assertEquals(response.status(), 200, "Expected HTTP 200 for existing user");
//
//        SingleUserResponse body = gson.fromJson(response.text(), SingleUserResponse.class);
//
//        Assert.assertEquals(body.getData().getId(), userId, "Returned user id should match requested id");
//        Assert.assertNotNull(body.getData().getEmail(), "User email should not be null");
//    }
//
//    @Test(description = "GET a non-existent user returns 404")
//    public void testGetUserNotFound() {
//        APIResponse response = userApi.getUserById(999);
//
//        Assert.assertEquals(response.status(), 404, "Expected HTTP 404 for non-existent user");
//    }
//
//    @Test(description = "POST creates a new user and returns 201")
//    public void testCreateUser() {
//        APIResponse response = userApi.createUser("John Doe", "QA Engineer");
//
//        Assert.assertEquals(response.status(), 201, "Expected HTTP 201 when creating a user");
//
//        CreateUserResponse body = gson.fromJson(response.text(), CreateUserResponse.class);
//
//        Assert.assertEquals(body.getName(), "John Doe");
//        Assert.assertEquals(body.getJob(), "QA Engineer");
//        Assert.assertNotNull(body.getId(), "Created user should have an id");
//    }
//
//    @Test(description = "PUT updates an existing user and returns 200")
//    public void testUpdateUser() {
//        APIResponse response = userApi.updateUser(2, "John Doe", "Senior QA Engineer");
//
//        Assert.assertEquals(response.status(), 200, "Expected HTTP 200 when updating a user");
//
//        UpdateUserResponse body = gson.fromJson(response.text(), UpdateUserResponse.class);
//
//        Assert.assertEquals(body.getJob(), "Senior QA Engineer");
//        Assert.assertNotNull(body.getUpdatedAt(), "Update response should include updatedAt timestamp");
//    }
//
//    @Test(description = "DELETE removes a user and returns 204")
//    public void testDeleteUser() {
//        APIResponse response = userApi.deleteUser(2);
//
//        Assert.assertEquals(response.status(), 204, "Expected HTTP 204 when deleting a user");
//    }
}
