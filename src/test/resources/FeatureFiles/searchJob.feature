@searchjob
Feature: Apply JOB Using search Bar

Background:
			Given user is on login page "https://www.naukri.com/nlogin/login?URL=https://www.naukri.com/mnjuser/homepage"
			When user Entered username and password
			Then user click on LoginBtn
			
Scenario: Apply to 10 jobs based on job description and skills
			Given user clicks on the search bar
			When user enters a job-related keyword
			And clicks on the Search button
			Then user is navigated to the searched jobs page
			When user filters jobs posted within the last seven days
			Then user applies to Ten jobs where job description contains at least Three matching skills
