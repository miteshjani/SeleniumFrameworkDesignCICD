Feature: Customer registration

  @Regression
  Scenario: Register a new customer successfully
    Given I am on the registration page
    When I submit the registration form with these details
      | firstName      | Mitesh                                |
      | lastName       | Jani                                  |
      | email          | mitesh.cucumber.registration@example.com |
      | mobile         | 9876543210                            |
      | occupation     | Engineer                              |
      | gender         | Male                                  |
      | password       | Test@123                              |
      | confirmPassword| Test@123                              |
    Then registration should succeed and the login page should be displayed
