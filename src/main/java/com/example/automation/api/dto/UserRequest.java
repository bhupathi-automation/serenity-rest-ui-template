package com.example.automation.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

//    @JsonProperty("user_name") // Maps JSON field "user_name" to "username"
//    private String username;

    private String name;
    private String email;
    private String password;
    private String title;

    @JsonProperty("birth_date")
    private Integer birthDate;

    @JsonProperty("birth_month")
    private Integer birthMonth;

    @JsonProperty("birth_year")
    private Integer birthYear;

    private String firstname;
    private String lastname;
    private String company;
    private String address1;
    private String address2;
    private String country;
    private Integer zipcode;
    private String state;
    private String city;

    @JsonProperty("mobile_number")
    private String mobile_number;

}
