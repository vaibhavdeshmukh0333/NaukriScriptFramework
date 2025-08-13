package stepdefination;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.HomePage;
import pom.JobDeatilsPage;
import pom.RecommendedPage;
import superclass.PropertyFileSetup;
import superclass.superclass;
import utilityclasses.customeException;
import utilityclasses.logUtils;
import utilityclasses.DataDriven;
import utilityclasses.ExtentReport;

public class RecommendedJob 
{
    private WebDriver driver;
    private HomePage homepage;
    private RecommendedPage recommendedPage;
    private JobDeatilsPage jobdetailspage;
    
    
    
    public RecommendedJob() 
    {
        driver = superclass.driver;
        homepage = PageFactory.initElements(driver, HomePage.class);
        recommendedPage=PageFactory.initElements(driver, RecommendedPage.class);
        jobdetailspage= PageFactory.initElements(driver, JobDeatilsPage.class);
    }

    @Given("user is logged in to Naukri")
    public void user_is_logged_in_to_naukri() 
    {
        try {
            String expectedUrl = PropertyFileSetup.property.getProperty("homePageURl");
            String actualUrl = driver.getCurrentUrl();

            ExtentReport.info("Verifying if user is logged in by checking the current URL.");
            if (actualUrl.equalsIgnoreCase(expectedUrl)) {
                logUtils.info("Actual URL matched expected: " + actualUrl);
                ExtentReport.pass("User is successfully logged in. URL matched: " + actualUrl);
            } else {
                logUtils.error("URL mismatch. Expected: " + expectedUrl + ", Actual: " + actualUrl);
                ExtentReport.fail("Login verification failed. Expected URL: " + expectedUrl + ", but got: " + actualUrl);
            }
        } catch (Exception e) {
            logUtils.error("Exception during login URL verification: " + e.getMessage());
            ExtentReport.fail("Exception during login verification: " + e.getMessage());
        }
    }

    @When("user hovers over the {string} menu")
    public void user_hovers_over_the_menu(String menuName) throws customeException {
        try {
            ExtentReport.info("Attempting to hover over menu: " + menuName);
            homepage.moveOnOptions(driver, menuName);
            logUtils.info("Hovered over the menu: " + menuName);
            ExtentReport.pass("Hovered over the '" + menuName + "' menu successfully.");
        } catch (Exception e) {
            logUtils.error("Error hovering over menu: " + menuName + ". Exception: " + e.getMessage());
            ExtentReport.fail("Failed to hover over menu: " + menuName + ". Error: " + e.getMessage());
            throw new customeException("Failed to hover over menu: " + e.getMessage());
        }
    }

    @When("user selects {string} from the dropdown")
    public void user_selects_from_the_dropdown(String dropdownOption) throws customeException {
        try {
            ExtentReport.info("Attempting to select dropdown option: " + dropdownOption);
            homepage.selectDropdown(driver, dropdownOption);
            logUtils.info("Selected dropdown option: " + dropdownOption);
            ExtentReport.pass("Successfully selected dropdown option: '" + dropdownOption + "'.");
        } catch (Exception e) {
            logUtils.error("Error selecting dropdown: " + dropdownOption + ". Exception: " + e.getMessage());
            ExtentReport.fail("Failed to select dropdown: " + dropdownOption + ". Error: " + e.getMessage());
            throw new customeException("Dropdown selection failed: " + e.getMessage());
        }
    }

    @Then("user should be redirected to the Recommended Jobs page")
    public void user_should_be_redirected_to_the_recommended_jobs_page() 
    {
        try 
        {
        	String expectedURL=PropertyFileSetup.property.getProperty("recommendedPageURL");
            Assert.assertEquals(expectedURL, driver.getCurrentUrl());
            logUtils.info("User is successfully redirected to the Recommended Jobs page.");
            ExtentReport.pass("Redirection to Recommended Jobs page verified successfully.");
        } catch (Exception e)
        {
            logUtils.error("Exception during page title verification: " + e.getMessage());
            ExtentReport.fail("Exception during redirection verification: " + e.getMessage());
        }
    }
    
    @When("user selects jobs based on matching skills and recent postings")
    public void user_selects_jobs_based_on_matching_skills_and_recent_postings() throws Exception 
    {
    	try 
    	{
            
            String userSkills =  superclass.getUserData().get(3).toString();
            List<String> userSkillList = Arrays.stream(userSkills.split(","))
            							.map(String::trim)          
            							.map(String::toLowerCase)    
            							.collect(Collectors.toList());
            
            // Step 2: Validate that skills list is not null or empty
            if (userSkills != null && !userSkills.isEmpty())
            {
                logUtils.info("User skills fetched successfully: " + userSkills);
                recommendedPage.getRecommendedJobsWithSkills(superclass.driver, userSkillList);
               
                logUtils.info("Jobs selected based on matching skills.");
                ExtentReport.pass("Jobs selected based on matching skills.");
            } 
            else 
            {
                logUtils.error("User skills are missing or empty.");
                ExtentReport.fail("User skills are not available to filter recommended jobs.");
                throw new customeException("User skills list is null or empty.");
            }
            
            jobdetailspage.checkSkillsAndApply();
            logUtils.info("apply");

        } catch (Exception e) {
            logUtils.error("Exception occurred while selecting jobs: " + e.getMessage());
            ExtentReport.fail("Failed to select jobs based on skills: " + e.getMessage());
            throw e; // rethrow to fail the scenario
        }

    }

    @Then("user applies to the matching jobs on Naukri")
    public void user_applies_to_the_matching_jobs_on_naukri()
    {
    	
    	
    	logUtils.info("Applying to the job.");
        ExtentReport.pass("Job application submitted.");
    }

   
}
