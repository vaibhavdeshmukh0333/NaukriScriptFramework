@ProfileUpdate
Feature: Update Naukri Profile

Background:
    Given user is on login page "https://www.naukri.com/nlogin/login?URL=https://www.naukri.com/mnjuser/homepage"
    When user Entered username and password
    Then user click on LoginBtn

Scenario: Update key skills in Naukri profile
    Given the user is on the "Home Page"
    When the user clicks on the "Complete Profile" option
    And the user is on the Profile Page
    And the user clicks on "Edit Key Skills"
    Then the user updates the profile
    And verifies the profile is successfully updated
