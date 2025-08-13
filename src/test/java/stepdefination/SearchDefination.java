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
import pom.SearchPage;
import superclass.PropertyFileSetup;
import superclass.superclass;
import utilityclasses.ExtentReport;
import utilityclasses.WaitUtil;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class SearchDefination
{
	
	WebDriver driver;
	SearchPage searchpage;
	
	public SearchDefination()
	{
		this.driver=superclass.driver;
		searchpage=PageFactory.initElements(driver,SearchPage.class);
	}
	
	
	
	

@Given("user clicks on the search bar")
public void user_clicks_on_the_search_bar() throws customeException
{
  try
  {
	  String expectedURL=PropertyFileSetup.property.getProperty("homePageURl");
	  WaitUtil.waitForUrl(driver, expectedURL,2);
	  Assert.assertEquals(expectedURL,driver.getCurrentUrl());
	  logUtils.info("User is on Home Page");
	  ExtentReport.info("User is on Home Page");
  }
  catch (Exception e)
  {
	logUtils.error("Error While User is not on Home Page");
	ExtentReport.fail("Error While User is not on Home Page");
	throw new customeException("Error While User is not on Home Page");
  }
  searchpage.clickOnSearchBar();
  
}

@When("user enters a job-related keyword")
public void user_enters_a_job_related_keyword() throws customeException 
{
	String skill=String.valueOf(superclass.listOfUserData.get("skills"));
	searchpage.enterSkill(skill);
}

@When("clicks on the Search button")
public void clicks_on_the_search_button() throws customeException
{
	 boolean searchFlag=searchpage.clickOnSearchButton();
	  
	  if(searchFlag)
	  {
		  logUtils.info("SuccessFully Search Jobs..");
		  ExtentReport.info("Successfully Search Jobs..");
	  }
	  else
	  {
		  logUtils.error("Failed to Search Jobs..");
		  ExtentReport.fail("Failed to Search Jobs..");
		  throw new customeException("Failed to Search Jobs..");
	  }

}

@Then("user is navigated to the searched jobs page")
public void user_is_navigated_to_the_searched_jobs_page() 
{
	
    logUtils.info("user is on login page");
}

@When("user filters jobs posted within the last seven days")
public void user_filters_jobs_posted_within_the_last_seven_days() throws InterruptedException, customeException
{
    //searchpage.filterFreshnessJob();
	//Thread.sleep(2000);
	//searchpage.selectSevenDays();
}

@Then("user applies to Ten jobs where job description contains at least Three matching skills")
public void user_applies_to_ten_jobs_where_job_description_contains_at_least_three_matching_skills() throws customeException 
{
	String skillsData=superclass.listOfUserData.get("skills").toString();
	List<String> convertList=Arrays.stream(skillsData.split(","))
								.map(String::trim)
								.map(String::toLowerCase)
								.collect(Collectors.toList());
	
	
	searchpage.applyJob(driver,convertList);
	
	
}



}
