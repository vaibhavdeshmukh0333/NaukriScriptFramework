package pom;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import superclass.PropertyFileSetup;
import utilityclasses.ActionsMethods;
import utilityclasses.WaitUtil;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class ProfilePage
{

	WebDriver driver;
	
	public ProfilePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="(//span[text()='editOneTheme'])[2]")
	private WebElement EditKeySkills;
	
	@FindBy(xpath="//button[text()='Save']")
	private WebElement saveButtonKeySkills;
	
	@FindBy(xpath="//p[text()='Success']")
	private WebElement updateProfileSuccessMsg;
	
	@FindBy(xpath="//p[text()='Key Skills have been successfully saved.']")
	private WebElement updateProfilekeySkillmeg;
	
	@FindBy(xpath="//div[@class='subhdn']/div[2]")
	private WebElement profileLastUpdate;
	
	
	public boolean clickOnkeySkillsEdit() throws customeException
	{
		
		try
		{
			
			ActionsMethods.elementClick(EditKeySkills);
			logUtils.success("Success: click on KeySkill Edit button.");
			return true;
		}
		catch (Exception e)
		{
			logUtils.error("Does not click on KeySkill Edit button.");
			throw new customeException("Does not click on KeySkill Edit button.");
		}
	}
	
	public boolean clickOnSaveButton() throws customeException
	{
		try
		{
			WaitUtil.waitForElementToBeClickable(driver,saveButtonKeySkills,2);
			ActionsMethods.ScrollIntoView(saveButtonKeySkills,driver);
			ActionsMethods.elementClick(saveButtonKeySkills);
			logUtils.success("Success: click on KeySkill Save button.");
			return true;
		}
		catch (Exception e)
		{
			logUtils.error("Does not click on KeySkill Save button.");
			throw new customeException("Does not click on KeySkill Save button.");
		}
	}
	
	public boolean verifyProfileUpdate() throws customeException
	{
		try
		{
			WaitUtil.waitForElementVisibility(driver,profileLastUpdate,2);
			Thread.sleep(2000);
			ActionsMethods.ScrollIntoView(profileLastUpdate,driver);
			String profilestatus=profileLastUpdate.getText();
			String sp[]=profilestatus.split("-");
			Assert.assertEquals(PropertyFileSetup.property.getProperty("profileStatus"),sp[1].trim());
			logUtils.success("Success:Update Profile.");
			return true;
		}
		catch (Exception e)
		{
			logUtils.error("Does not Update Prfile.");
			throw new customeException("Does not Update Prfile.");
		}
	}
}
