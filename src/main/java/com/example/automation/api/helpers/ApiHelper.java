package com.example.automation.api.helpers;

import com.example.automation.api.clients.CommonApiClient;
import com.example.automation.api.dto.UserAccount;
import com.example.automation.data.factories.UserAccountBuilder;

public class ApiHelper {

    private final UserHelper userHelper = new UserHelper();
    private final CommonApiClient apiClient = new CommonApiClient();

    public void deleteUser(String id){
        userHelper.deleteUser(id);
    }

    // delete using form params (email,password)
    public void deleteUserByCredentials(String email, String password) {
        if (email == null || password == null) {
            System.err.println("No credentials provided for deleteUserByCredentials()");
            return;
        }
        UserAccount userAccount = UserAccountBuilder.customUser().withEmail(email).withPassword(password).build();
        apiClient.deleteForm(ApiEndPoint.DELETE_USER, userAccount).then().statusCode(200);
        System.out.println("INFO - Created user with email: " + email + " has been deleted.");
    }

    public void deleteUser(String path, Object formParams){
        apiClient.delete(path, formParams);
    }

}
