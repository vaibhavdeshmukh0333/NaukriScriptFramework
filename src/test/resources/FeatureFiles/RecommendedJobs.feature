@RecommendedJob
Feature: Apply Recommended Job from Naukr


Background:
    Given user is on login page "https://www.naukri.com/nlogin/login?URL=https://www.naukri.com/mnjuser/homepage"
    When user Entered username and password
    Then user click on LoginBtn
			
  Scenario: Navigate to Recommended Jobs Page
    Given user is logged in to Naukri
    When user hovers over the "Jobs" menu
    And user selects "Recommended Jobs" from the dropdown
    Then user should be redirected to the Recommended Jobs page
    When user selects jobs based on matching skills and recent postings
    Then user applies to the matching jobs on Naukri
    And user logs the applied job information to the report
    And if redirected to an external site, user closes the tab and logs the redirection
    

  	
