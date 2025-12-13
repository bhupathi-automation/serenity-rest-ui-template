Feature: Login UI
  In order to access secure pages
  As an end-user
  I want to login using the UI


  @ui @smoke
  Scenario: Verify successful login with valid credentials
    Given the login page is open
    When user login with valid username and password
    Then user should see the homepage