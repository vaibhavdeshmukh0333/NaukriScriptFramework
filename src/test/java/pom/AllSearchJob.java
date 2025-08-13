package pom;

import java.util.Arrays;
import java.util.List;import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilityclasses.ExtentReport;
import utilityclasses.WaitUtil;
import utilityclasses.logUtils;

public class AllSearchJob 
{
	WebDriver driver;
	
	public AllSearchJob(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[contains(@class,'jobtuple')]/div")
	List<WebElement> allJObs;
	
	
	
	
	public void applyJObs(WebDriver driver,String skills)
	{
		WaitUtil.waitForElementVisibility(driver,allJObs.get(0),2);
		boolean applyFlag = false;
	    int appliedJobs = 0;
		try
		{
		
			 for (WebElement jobElement : allJObs)
		     {
		        	//check job apply more than 10
		            if (appliedJobs >= 10)
		            {
		                logUtils.info("Daily job application limit reached (10 jobs).");
		                ExtentReport.info("Daily job application limit reached (10 jobs).");
		                break;
		            }
		     }
			WebElement jobTitle=driver.findElement(By.xpath(".//a[contains(@class,\"title\")]"));
			
			// Extract all job skills from the page
			List<WebElement> allSkills = driver.findElements(By.xpath(".//div[contains(@class,\"row5\")]/ul/li"));
			List<String> convertSkills = allSkills.stream()
			    .map(e -> e.getText().toLowerCase())
			    .collect(Collectors.toList());

			// Convert user skill string into a list
			List<String> convertUserSkill = Arrays.stream(skills.split(","))
			    .map(String::trim)
			    .map(String::toLowerCase)
			    .collect(Collectors.toList());

			// Compare user skills with job skills
			long countMatchedSkill = convertUserSkill.stream()
			    .filter(userSkill -> convertSkills.stream()
			        .anyMatch(jobSkill -> jobSkill.contains(userSkill)))
			    .count();

			
            
		}
		catch (Exception e) 
		{
			// TODO: handle exception
		}
		
	}
	
	
	
}
