package com.example.automation.api.helpers;

import java.util.ArrayList;
import java.util.List;

/**
 * Usage guide:
 * Purpose: Track API resources created by tests per thread and perform ordered cleanup.
 * Threading: Uses a ThreadLocal<List<ResourceRef>> named `created` so each test thread keeps its own list.
 *
 * Registration:
 *   - registerUserCredentials(String email, String password)
 *       Register credentials for a user that will require cleanup later (useful when ID is not available).
 *   - Consider adding registerUserId(String id)
 *       Register a created user's ID when only the ID is returned by the API.
 *
 * Cleanup (cleanup(ApiHelper apiHelper)):
 *   - Iterates resources in reverse creation order to reduce dependency issues.
 *   - For type "user":
 *       * If both email and password are present -> apiHelper.deleteUserByCredentials(email, password)
 *       * Else if id is present -> apiHelper.deleteUser(id)
 *       * Else logs a skip message to System.err
 *   - Exceptions during deletion are caught and logged to System.err.
 *   - Always removes the ThreadLocal list at the end (created.remove()) to avoid leaks.
 *
 * ResourceRef:
 *   - Fields: type, id, email, password
 *
 * ApiHelper contract (expected):
 *   - void deleteUserByCredentials(String email, String password)
 *   - void deleteUser(String id)
 *
 * Recommendation:
 *   - Always call cleanup in test teardown (e.g., @AfterEach) to avoid leftover resources.
 */

public class APITestDataManager {
    private static final ThreadLocal<List<ResourceRef>> created = ThreadLocal.withInitial(ArrayList::new);

    // register just credentials (useful when feature provides them before creation)
    public static void registerUserCredentials(String email, String password) {
        created.get().add(new ResourceRef("user", email, password));
    }

    public static void cleanup(ApiHelper apiHelper) {
        // cleanup in reverse order to avoid dependencies
        List<ResourceRef> list = created.get();
        for (int i = list.size() - 1; i >= 0; i--) {
            ResourceRef r = list.get(i);
            try {
                if ("user".equalsIgnoreCase(r.type)) {
                    if (r.email != null && r.password != null) {
                        // prefer credentials-based deletion when available
                        apiHelper.deleteUserByCredentials(r.email, r.password);
                    } else if (r.id != null) {
                        apiHelper.deleteUser(r.id);
                    } else {
                        System.err.println("No id or credentials for user resource cleanup; skipping");
                    }
                }
                // add other types as needed
            } catch (Exception e) {
                System.err.println("Failed to cleanup " + r.type + ":" + r.id + " -> " + e.getMessage());
            }
        }
        created.remove();
    }

    static class ResourceRef {
        String type;
        String id;
        String email;
        String password;
        ResourceRef(String t, String email, String password) {
            this.type = t; this.email = email; this.password = password;
        }
    }
}
