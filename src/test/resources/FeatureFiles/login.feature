@login
Feature: User login
	
Scenario: Login with Valid Credential
	    Given user is on login page "https://www.naukri.com/nlogin/login?URL=https://www.naukri.com/mnjuser/homepage"
	    When user Entered username and password
	    Then user click on LoginBtn