package pom;

import java.util.List;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import superclass.superclass;
import utilityclasses.ActionsMethods;
import utilityclasses.WaitUtil;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class HomePage
{

	WebDriver driver;

	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this); // <-- Missing this line
	}

	@FindBy(xpath = "//a[@title='Recommended Jobs']/parent::li/parent::ul/li/a/div")
	private List<WebElement> allOptions;


	@FindBy(xpath = "//html[@lang='en']/body/div/div[2]/nav/ul/li[1]/div[1]/ul[1]/li/a[1]/div[1]")
	private List<WebElement> dropDownOptions;
	
	@FindBy(xpath="(//div[@class='content'])[1]/div[1]/div[3]/div/div[3]/div[2]/a")
	private WebElement completeProfile;
	
	
	
	
	public void moveOnOptions(WebDriver driver,String name) throws customeException
	{
		try
		{
			if(allOptions.size()>0)
			{
				for(WebElement option:allOptions)
				{
					
					if(option.getText().equalsIgnoreCase(name))
					{
						boolean flag=ActionsMethods.actionmovetoElement(driver,option);
						if(flag==true)
						{
							logUtils.info("Move to Element Successfully..");
							break;
						}
						else
						{
							logUtils.error("does not move to element becuase driver is getting null..");
							break;
						}
					}
				}
			}
		}
		catch (Exception e)
		{
			throw new customeException("No such option found");
		}
			
	}
	
	public void selectDropdown(WebDriver driver, String name) throws customeException
	{
		try
		{
			WaitUtil.waitForElementVisibility(driver,dropDownOptions.get(0), 2);
			for(WebElement option:dropDownOptions)
			{
				System.out.println(option.getText());
				if(option.getText().equalsIgnoreCase(name))
				{
					boolean flag=ActionsMethods.actionclicktoElement(driver,option);
					if(flag==true)
					{
						logUtils.info("click on Element Successfully..");
						break;
					}
					else
					{
						logUtils.error("Click on element becuase driver is getting null..");
						break;
					}
				}
			}
		}
		catch (Exception e) {
			throw new customeException("No such option found");
		}
	}
	
	
	public boolean clickOnCompleteProfile() throws customeException
	{
		try
		{
			WaitUtil.waitForElementToBeClickable(driver,completeProfile,10);
			if(completeProfile.isDisplayed() && completeProfile.isEnabled())
			{
				ActionsMethods.elementClick(completeProfile);
				logUtils.success("SuccessFully click on complete profile option");
			}
			return true;
		}
		catch (Exception e) 
		{
			logUtils.error("Does not click on complete profile.");
			throw new customeException("Does not click on complete profile: "+e.getMessage());
		}
	}
	
}
