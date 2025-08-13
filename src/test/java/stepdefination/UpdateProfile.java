package stepdefination;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.HomePage;
import pom.ProfilePage;
import superclass.PropertyFileSetup;
import superclass.superclass;
import utilityclasses.WaitUtil;
import utilityclasses.customeException;
import utilityclasses.logUtils;
import utilityclasses.screenShot;
import utilityclasses.ExtentReport;

public class UpdateProfile 
{
	
	WebDriver driver;
	HomePage homepage;
	ProfilePage profilePage;
	
	public UpdateProfile() 
	{
		driver=superclass.driver;
		homepage=PageFactory.initElements(driver,HomePage.class);
		profilePage=PageFactory.initElements(driver, ProfilePage.class);
	}

	
	

	@Given("the user is on the {string}")
	public void the_user_is_on_the(String string) throws customeException
	{
		try
		{
			ExtentReport.info("Verifying if user is on the home page");
			WaitUtil.waitForUrl(driver,PropertyFileSetup.property.getProperty("homePageURl"), 10);
			Assert.assertEquals(PropertyFileSetup.property.getProperty("homePageURl"), driver.getCurrentUrl());
			logUtils.success("Actual and expected Home Page Url is matched successfully");
			ExtentReport.pass("Successfully verified user is on the home page");
		}
		catch (Exception e) 
		{
			logUtils.error("Actual and expected Home Page Url does not matched. check url");
			ExtentReport.fail("Failed to verify home page URL: " + e.getMessage());
			throw new customeException("Actual and expected Home Page Url does not matched. check url: "+e.getMessage());
		}

	}

	@When("the user clicks on the {string} option")
	public void the_user_clicks_on_the_option(String string) throws customeException
	{
		ExtentReport.info("Attempting to click on Complete Profile option");
		boolean flag=homepage.clickOnCompleteProfile();
		if(flag==true)
		{
			logUtils.success("SuccessFully click on Complete profile option");
			ExtentReport.pass("Successfully clicked on Complete Profile option");
		}
		else 
		{
			logUtils.success("Does not click on Complete profile option");
			ExtentReport.fail("Failed to click on Complete Profile option");
		}

	}

	@When("the user is on the Profile Page")
	public void the_user_is_on_the_profile_page() throws customeException 
	{
		try
		{
			ExtentReport.info("Verifying if user is on the Profile Page");
			WaitUtil.waitForUrl(driver,PropertyFileSetup.property.getProperty("profileURL"), 10);
			Assert.assertEquals(PropertyFileSetup.property.getProperty("profileURL"), driver.getCurrentUrl());
			logUtils.success("Actual and expected profile Url is matched successfully");
			ExtentReport.pass("Successfully verified user is on the Profile Page");
		}
		catch (Exception e) 
		{
			logUtils.error("Actual and expected profile Url does not matched. check url");
			ExtentReport.fail("Failed to verify Profile Page URL: " + e.getMessage());
			throw new customeException("Actual and expected profile Url does not matched. check url: "+e.getMessage());
		}

	}

	@When("the user clicks on {string}")
	public void the_user_clicks_on(String string) throws customeException 
	{
		ExtentReport.info("Attempting to click on Key Skills Edit option");
		boolean flag=profilePage.clickOnkeySkillsEdit();
		if(flag==true)
		{
			logUtils.success("SuccessFully click on KeySkill Edit option");
			ExtentReport.pass("Successfully clicked on Key Skills Edit option");
		}
		else 
		{
			logUtils.success("Does not click on KeySkill Edit option");
			ExtentReport.fail("Failed to click on Key Skills Edit option");
		}
	}

	@Then("the user updates the profile")
	public void the_user_updates_the_profile() throws customeException 
	{
		ExtentReport.info("Attempting to update the profile");
		boolean flag=profilePage.clickOnSaveButton();
		if(flag=true)
		{
			logUtils.success("Success:click on Update Profile");
			ExtentReport.pass("Successfully updated the profile");
		}
		else
		{
			logUtils.failure("FAILURE:Does not click on Profile Update");
			ExtentReport.fail("Failed to update the profile");
		}
	}

	@Then("verifies the profile is successfully updated")
	public void verifies_the_profile_is_successfully_updated() throws customeException, InterruptedException 
	{
		ExtentReport.info("Verifying if profile was successfully updated");
		boolean flag=profilePage.verifyProfileUpdate();
		Thread.sleep(4000);
		if(flag=true)
		{
			logUtils.success("Success: Update Profile");
			String path=screenShot.captureBase64Screenshot(driver);
			ExtentReport.success("Successfully Update Profile", path);
			
		}
		else
		{
			logUtils.failure("FAILURE: Profile Does not Update");
			ExtentReport.fail("Failed to verify profile update");
		}
	    
	}



}
