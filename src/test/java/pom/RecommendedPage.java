package pom;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import superclass.PropertyFileSetup;
import utilityclasses.ActionsMethods;
import utilityclasses.ExtentReport;
import utilityclasses.WaitUtil;
import utilityclasses.WindowHandle;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class RecommendedPage 
{
	WebDriver driver;
	JobDeatilsPage jobdetailspage;
	public RecommendedPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		jobdetailspage=PageFactory.initElements(driver, JobDeatilsPage.class);
	}
	
	
	@FindBy(xpath="//article[contains(@class, 'jobTuple')]")
	private List<WebElement> jobCards;

	
	
	public boolean getRecommendedJobsWithSkills(WebDriver driver, List<String> userSkills) throws customeException
	{
	    boolean applyFlag = false;
	    int appliedJobs = 0;

	    try 
	    {
	        // Wait for the job list to load
	        WaitUtil.waitForElementVisibility(driver, jobCards.get(0), 2);

	        for (WebElement jobElement : jobCards)
	        {
	        	//check job apply more than 10
	            if (appliedJobs >= 10)
	            {
	                logUtils.info("Daily job application limit reached (10 jobs).");
	                ExtentReport.info("Daily job application limit reached (10 jobs).");
	                break;
	            }

	            // Get job title from current card
	            WebElement jobLink = jobElement.findElement(By.xpath(".//div[contains(@class,'jobTupleHeader')]/div/p"));

	            // Get skills from current card using relative XPath
	            String jobSkillXpath = PropertyFileSetup.property.getProperty("jobSkillsXpathRecommendedJObPage");
	            List<WebElement> jobSkills = jobElement.findElements(By.xpath(jobSkillXpath));

	            // Convert job skills to lowercase string list
	            List<String> convertJobSkill = jobSkills.stream()
	                .map(e -> e.getText().toLowerCase())
	                .collect(Collectors.toList());

	            // Compare user skills with job skills
	            long matchedSkillCount = userSkills.stream()
	                .filter(userSkill -> convertJobSkill.stream()
	                    .anyMatch(jobSkill -> jobSkill.contains(userSkill.toLowerCase())))
	                .count();

	            ExtentReport.info("Job Title: " + jobLink.getText() + " | Matched Skills: " + matchedSkillCount);

	            if (matchedSkillCount >= 3) 
	            {
	                logUtils.info("Clicking job: " + jobLink.getText() + " | Matching Skills: " + matchedSkillCount);
	                ActionsMethods.elementClick(jobLink);

	                Thread.sleep(1500);
	                WindowHandle.switchToNewWindow(driver);

	                String expectedJobPageURL = PropertyFileSetup.property.getProperty("newJObPageURl");

	                if (!driver.getCurrentUrl().contains(expectedJobPageURL)) 
	                {
	                	//call apply job method if successfully apply then return true
	                    applyFlag = jobdetailspage.checkSkillsAndApply();
	                    //if return true apply job then increment appliedjob 
	                    if (applyFlag)
	                    {
	                        appliedJobs++;
	                    }
	                } 
	                else
	                {
	                    driver.close();
	                    logUtils.info("Redirected to external page. Closed tab.");
	                }

	                WindowHandle.switchToParentWindow(driver);
	            }
	            else
	            {
	                logUtils.error("Insufficient skills: at least 3 skills are required.");
	                ExtentReport.getTest().fail("Insufficient skills: at least 3 skills are required.");
	            }
	        }

	    } 
	    catch (Exception e)
	    {
	        logUtils.error("Error while matching job skills: " + e.getMessage());
	        ExtentReport.fail("Error during job skill filtering: " + e.getMessage());
	        throw new customeException("Error during job skill filtering: " + e.getMessage());
	    }

	    return applyFlag;
	}
	
}
