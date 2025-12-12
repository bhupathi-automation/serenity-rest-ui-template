package com.example.automation.data.factories;

import com.example.automation.api.dto.Address;
import com.example.automation.api.dto.UserRequest;
import com.example.automation.config.ConfigManager;

public class UserRequestBuilder {
    private String name = "Engineer";
    private String email = "Engineer@test.com";
    private String password = ConfigManager.get("env/dev.properties","default.user.password");
    private String title = "Mr";
    private Integer birthDate = 1;
    private Integer birthMonth = 1;
    private Integer birthYear = 1990;
    private String firstname = "UserFirstName";
    private String lastname = "UserLastName";
    private String company = "Google";
    private String address1 = new Address(123, "Ayodhya Nagar", "JP Nagar").toString();
    private String address2 = "Near More Super Market";
    private String country = "India";
    private Integer zipcode = 560011;
    private String state = "Karnataka";
    private String city = "Bangalore";
    private String mobileNumber = String.valueOf(9988);

    public UserRequestBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public UserRequestBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public UserRequestBuilder withPassword(String password) {
        this.password = password;
        return this;
    }

    public UserRequestBuilder withTitle(String title) {
        this.title = title;
        return this;
    }

    public UserRequestBuilder withBirthDate(Integer birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    public UserRequestBuilder withBirthMonth(Integer birthMonth) {
        this.birthMonth = birthMonth;
        return this;
    }

    public UserRequestBuilder withBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
        return this;
    }

    public UserRequestBuilder withFirstname(String firstname) {
        this.firstname = firstname;
        return this;
    }

    public UserRequestBuilder withLastname(String lastname) {
        this.lastname = lastname;
        return this;
    }

    public UserRequestBuilder withCompany(String company) {
        this.company = company;
        return this;
    }

    public UserRequestBuilder withAddress1(String address1) {
        this.address1 = address1;
        return this;
    }

    public UserRequestBuilder withAddress2(String address2) {
        this.address2 = address2;
        return this;
    }

    public UserRequestBuilder withCountry(String country) {
        this.country = country;
        return this;
    }

    public UserRequestBuilder withZipcode(Integer zipcode) {
        this.zipcode = zipcode;
        return this;
    }

    public UserRequestBuilder withState(String state) {
        this.state = state;
        return this;
    }

    public UserRequestBuilder withCity(String city) {
        this.city = city;
        return this;
    }

    public UserRequestBuilder withMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
        return this;
    }

    public UserRequest build() {
        UserRequest req = new UserRequest();
        req.setName(name);
        req.setEmail(email);
        req.setPassword(password);
        req.setTitle(title);
        req.setBirthDate(birthDate);
        req.setBirthMonth(birthMonth);
        req.setBirthYear(birthYear);
        req.setFirstname(firstname);
        req.setLastname(lastname);
        req.setCompany(company);
        req.setAddress1(address1);
        req.setAddress2(address2);
        req.setCountry(country);
        req.setZipcode(zipcode);
        req.setState(state);
        req.setCity(city);
        req.setMobile_number(mobileNumber);
        return req;
    }

    public static UserRequestBuilder defaultUser() {
        return new UserRequestBuilder();
    }

    public static UserRequestBuilder customUser(){
        return new UserRequestBuilder();
    }
}
