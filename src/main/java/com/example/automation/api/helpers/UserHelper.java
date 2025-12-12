package com.example.automation.api.helpers;

import com.example.automation.api.clients.CommonApiClient;
import com.example.automation.api.dto.UserAccount;
import com.example.automation.api.dto.UserRequest;
import com.example.automation.api.dto.UserResponse;
import com.example.automation.api.validators.SchemaValidator;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class UserHelper {
    private final CommonApiClient client = new CommonApiClient();

    // call POST /users as JSON and return DTO (with retry)
    // Register created user credentials for cleanup (no id returned by API)
    public UserResponse createUser(UserRequest req) {
        Response r = RetryPolicy.retry(() -> client.postJson("/users", req), 3, 500);
        r.then().statusCode(201);
        UserResponse resp = r.as(UserResponse.class);

        // register credentials for cleanup
        String email = (req != null) ? req.getEmail() : null;
        String password = (req != null) ? req.getPassword() : null;
        if (email != null && password != null) {
            // API doesn't return id, so store credentials instead
            APITestDataManager.registerUserCredentials(email, password);
        }

        return resp;
    }

    // call POST /users form-encoded
    public UserResponse createUserAsForm(UserRequest req) {
        Response r = RetryPolicy.retry(() -> client.postForm("/users", req), 3, 500);
        r.then().statusCode(201);
        UserResponse resp = r.as(UserResponse.class);

        String email = (req != null) ? req.getEmail() : null;
        String password = (req != null) ? req.getPassword() : null;
        if (email != null && password != null) {
            APITestDataManager.registerUserCredentials(email, password);
        }
        return resp;
    }

    // delete by id if supported (kept for compatibility)
    public void deleteUser(String id) {
        if (id == null) {
            System.err.println("deleteUser called with null id; skipping");
            return;
        }
        client.get("/users/" + id).then().statusCode(200);
    }

    // delete using email/password form params
    public void deleteUserByCredentials(String email, String password) {
        if (email == null || password == null) {
            System.err.println("No credentials provided for deleteUserByCredentials()");
            return;
        }
        Map<String, String> params = new HashMap<>();
        params.put("email", email);
        params.put("password", password);
        client.deleteForm("/users/delete", params).then().statusCode(200);
    }

    public Response getUserRaw(String id) {
        return client.get("/users/" + id);
    }

    public void validateSchema(Response r, String schemaPath) {
        SchemaValidator.validate(r, schemaPath);
    }
}
