package pom;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilityclasses.ActionsMethods;
import utilityclasses.ExtentReport;
import utilityclasses.WaitUtil;
import utilityclasses.WindowHandle;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class JobDeatilsPage 
{
	
	WebDriver driver;
	
	public JobDeatilsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//span[text()='Keyskills']")
	private WebElement keySkills;
	 
	@FindBy(xpath="//span[text()='Keyskills']/parent::div/i")
	private WebElement keySkillsCheckBox;
	
	@FindBy(xpath="(//button[contains(@id,\"apply-button\")])[1]")
	private WebElement applyButton;
	
	@FindBy(xpath="//section[2]/div[3]/div[1]")
	private WebElement jobDescripation;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div/div/header/h1")
	private WebElement title;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div/div/div[2]/a")
	private WebElement companyName;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div/div[2]/div[1]/div/span")
	private WebElement exp;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div/div[2]/div[2]/span")
	private WebElement location;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div[2]/div/span/span")
	private WebElement postedBy;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div[2]/div/span[2]/span")
	private WebElement opening;
	
	@FindBy(xpath="//section[contains(@id,\"job_header\")]/div[2]/div/span[3]/span")
	private WebElement applicants;
	
	
	public boolean checkSkillsAndApply() 
	{
	    boolean keySkillFlag = false;
	    boolean applyflag=false;
	    try
	    {
	        // Wait for new tab to open and switch to it
	    	//Thread.sleep(2000); // Allow time for the tab to open
	        //WindowHandel.switchToNewWindow(driver);

	        // Scroll to Key Skills section
	        ActionsMethods.ScrollIntoView(keySkills, driver);
	        WaitUtil.waitForElementVisibility(driver, keySkills, 5);

	        try 
	        {
	        	System.out.println(keySkillsCheckBox.isDisplayed());
	            if (keySkillsCheckBox.isDisplayed()) 
	            {
	                String checkboxClass = keySkillsCheckBox.getAttribute("class");
	                keySkillFlag = checkboxClass.contains("checked") || checkboxClass.contains("selected");	
	            }
	            
	        } 
	        catch (Exception e) 
	        {
	            logUtils.warning("KeySkills checkbox not interactable. Skipping skill check: " + e.getMessage());
				ExtentReport.warning("KeySkills checkbox not interactable. Skipping skill check: " + e.getMessage());
				throw new customeException("KeySkills checkbox not interactable. Skipping skill check: " + e.getMessage());
			}

	        // Proceed to apply regardless of checkbox check (|| true used for now)
	        if (keySkillFlag || true) 
	        {
	            ActionsMethods.ScrollIntoView(applyButton, driver);
	            if (applyButton.isDisplayed() && applyButton.isEnabled())
	            {
	                ActionsMethods.elementClick(applyButton);
	                logUtils.info("Applied to job.");
	                ExtentReport.pass("Applied to job successfully.");
	                applyflag=true;
	            }
	            else 
	            {
	                logUtils.warning("Apply button not clickable.");
	                ExtentReport.warning("Apply button is either not visible or not enabled.");
	            }
	        } 
			else
			{
	            logUtils.failure("KeySkills checkbox not selected. Skipping this job.");
	            ExtentReport.fail("KeySkills checkbox not selected. Job skipped.");
	            
	        }
	       
	    } 
		catch (Exception e) 
		{
	        logUtils.error("Error during apply process: " + e.getMessage());
	        ExtentReport.fail("Exception while applying to job: " + e.getMessage());
	    } 
		finally 
		{
	        // Optional: close job tab and return to parent
	        driver.close(); // Closes job tab
	        WindowHandle.switchToParentWindow(driver); // Returns to job list tab
	    }
	    return applyflag;
	}

}
