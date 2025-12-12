Feature: Login UI
  In order to access secure pages
  As an end-user
  I want to login using the UI


  @ui @smoke
  Scenario: Successful login
    Given the login page is open
    When I login with username "joe" and password "password"
    Then I should see the dashboard page