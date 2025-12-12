package com.example.automation.data.factories;

import com.example.automation.api.dto.UserAccount;
import com.example.automation.config.ConfigManager;

public class UserAccountBuilder {
    private String email = "Engineer1@test.com";
    private String password = ConfigManager.get("env/dev.properties","default.user.password");

    public UserAccountBuilder withEmail(String email) {
        this.email = email;
        return this;
    }
    public UserAccountBuilder withPassword(String password) {
        this.password = password;
        return this;
    }

    public UserAccount build() {
        return new UserAccount(email, password);
    }

    public static UserAccountBuilder defaultUser() {
        return new UserAccountBuilder();
    }

    public static UserAccountBuilder customUser() {
        return new UserAccountBuilder();
    }

//    public static void main(String[] args) {
//        UserAccount obj = UserAccountBuilder.defaultUser().withEmail("test@test.com").build();
//        System.out.println(obj.toString());
//        System.out.println(ConfigManager.get("default.user.password"));
//    }
}
