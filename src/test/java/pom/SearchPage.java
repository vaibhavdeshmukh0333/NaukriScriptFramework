package pom;

import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import superclass.PropertyFileSetup;
import utilityclasses.ActionsMethods;
import utilityclasses.ExtentReport;
import utilityclasses.WaitUtil;

import utilityclasses.WindowHandle;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class SearchPage 
{
	//decleard WebDriver variable
	WebDriver driver;
	
	/**
	 * Create Constructor for driver initialize
	 * @param driver
	 */
	public SearchPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	/**
	 * all WebElement
	 */
	@FindBy(xpath="//span[text()='Search jobs here']")
	private WebElement searchBar;
	
	@FindBy(xpath="//input[contains(@class,'suggestor-input ')]")
	private WebElement enterSkillKeyword;
	
	@FindBy(xpath="//span[text()='Search']")
	private WebElement searchBtn;
	
	@FindBy(xpath="//button[contains(@id,\"filter-freshness\")]")
	private WebElement selectFreshnessDropDown;
	
	
	@FindBy(xpath="//button[contains(@id,\"filter-freshness\")]/parent::div/ul/li[3]")
	private WebElement selectSevenDays;
	
	
	@FindBy(xpath="//div[contains(@class,'srp-jobtuple-wrapper')]/div[@class]")
	private List<WebElement> allJobTuple;
	
	@FindBy(xpath="//div[contains(@class,'srp-jobtuple-wrapper')]/div[@class]/div[contains(@class,'row5')]/ul/li")
	private List<WebElement> allskills;
	
	@FindBy(xpath="(//button[@id])[1]")
	private WebElement applyButton;
	
	@FindBy(xpath="//div[@class='_chatBotContainer']")
	private WebElement  chatBotContainer;
	
	@FindBy(xpath="//ul[contains(@id,'chatList')]/li[contains(@class,'botI')]/div[contains(@class,'botMsg')]/div/span")
	private List<WebElement> allQuestions;
	
	@FindBy(xpath="//div[contains(@class,'_chatBotContainer')]/div/div/div[contains(@class,'chatbot_MessageContainer')]/div/div")
	private WebElement answer;
	
	@FindBy(xpath="//div[contains(@class,'_chatBotContainer')]/div/div/div[contains(@class,'chatbot_MessageContainer')]/div/div/div/input[@type]")
	private List<WebElement> selectCheckBox;
	
	@FindBy(xpath="//div[contains(@class,'_chatBotContainer')]/div/div/div[contains(@class,'chatbot_MessageContainer')]/div/div/div/div/div/div[@class='textArea']")
	private WebElement textBoxInput;
	
	@FindBy(xpath="//div[contains(@class,'_chatBotContainer')]/div/div/div[contains(@class,'chatbot_MessageContainer')]/div/div/div[@class]//div[@class]/input[@type]")
	private List<WebElement> radioBtn;
	
	@FindBy(xpath="//div[contains(@class,'chatbot_Nav')]/div")
	private WebElement closeChatBot;
	
	@FindBy(xpath="//span[contains(text(),'Skip this question')]")
	private WebElement skipQuestion;
	
	/**
	 * Click on Search bar method
	 * @return
	 * @throws customeException
	 */
	public boolean clickOnSearchBar() throws customeException
	{
		//WaitUtil.waitForElementVisibility(driver,searchBtn,2);
		try
		{
			if(searchBar.isDisplayed())
			{
				searchBar.click();
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			logUtils.error("Error While Clicking on Search Bar: " + e.getMessage());
			ExtentReport.fail("Error While Clicking on Search Bar: " + e.getMessage());
			throw new customeException("Error While Clicking on Search Bar: " + e.getMessage());
		}
	}

	/**
	 * Enter Skills in Search ber options
	 * @param skillList
	 * @return
	 * @throws customeException
	 */
	public boolean enterSkill(String skillList) throws customeException
	{
		WaitUtil.waitForElementVisibility(driver,enterSkillKeyword,2);

		try
		{
			if(enterSkillKeyword.isDisplayed())
			{
				enterSkillKeyword.sendKeys(skillList);
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			logUtils.error("Error While Entering Skill: " + e.getMessage());
			ExtentReport.fail("Error While Entering Skill: " + e.getMessage());
			throw new customeException("Error While Entering Skill: " + e.getMessage());
		}

	}
	

	/**
	 * click on search bar butoon option option
	 * @return
	 * @throws customeException
	 */
	public boolean clickOnSearchButton() throws customeException
	{
		WaitUtil.waitForElementVisibility(driver,searchBtn,2);
		try
		{
			
			if(searchBtn.isDisplayed())
			{
				searchBtn.click();
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			logUtils.error("Error While Clicking on Search Button: " + e.getMessage());
			ExtentReport.fail("Error While Clicking on Search Button: " + e.getMessage());
			throw new customeException("Error While Clicking on Search Button: " + e.getMessage());
		}
	}
	
	/**
	 * Filter Feeshness Job
	 * @return
	 * @throws customeException
	 */
	public boolean filterFreshnessJob() throws customeException
	{
		WaitUtil.waitForElementVisibility(driver,selectFreshnessDropDown,2);
		try
		{
			ActionsMethods.ScrollIntoView(selectFreshnessDropDown, driver);
			if(selectFreshnessDropDown.isDisplayed())
			{
				ActionsMethods.elementClick(selectFreshnessDropDown);
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			logUtils.error("Error While Filtering Freshness Job: " + e.getMessage());
			ExtentReport.fail("Error While Filtering Freshness Job: " + e.getMessage());
			throw new customeException("Error While Filtering Freshness Job: " + e.getMessage());
		}
	}
	
	/**
	 * Filter before 7 days
	 * @return
	 * @throws customeException
	 */
	public boolean selectSevenDays() throws customeException
	{
		WaitUtil.waitForElementVisibility(driver,selectSevenDays,2);
		try
		{
			if(selectSevenDays.isDisplayed())
			{
				ActionsMethods.elementClick(selectSevenDays);
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			logUtils.error("Error While Selecting Seven Days: " + e.getMessage());
			ExtentReport.fail("Error While Selecting Seven Days: " + e.getMessage());
			throw new customeException("Error While Selecting Seven Days: " + e.getMessage());
		}
	}
	
	
	/**
	 * Apply Job method it apply based on matching skills
	 * @param driver
	 * @param expectedSkill
	 * @throws customeException
	 */
	public void applyJob(WebDriver driver,List<String> expectedSkill) throws customeException
	{
		boolean appliedJobFlag=false;
		int applyJobCount=0;
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		try 
		{
			for (WebElement singleTuple : allJobTuple)
			{
				
				if(applyJobCount>5)
				{
					logUtils.info("Search job application limit reached (5 jobs).");
	                ExtentReport.info("Search job application limit reached (5 jobs).");
	                break;
				}
				
				Thread.sleep(1000);
				//find job title link element
				WebElement jobTitleLink=driver.findElement(By.xpath("//a[contains(@class,'title')]"));
				
				Thread.sleep(1000);
				//find all skills of tuple jobtitle
				List<WebElement> allSkills=driver
						.findElements(By.xpath("//div[contains(@class,'srp-jobtuple-wrapper')]/div[@class]/div[contains(@class,'row5')]/ul/li"));
				
				Thread.sleep(1000);
				//convert Skills into String for verify skills as per required
				List<String> convertSkill=allSkills.stream()
											.map(s -> s.getText().toLowerCase())
											.collect(Collectors.toList());
				Thread.sleep(2000);
				long countSkill=expectedSkill.stream()
								.filter(skill-> convertSkill
								.stream()
								.anyMatch(convert->convert.contains(skill.toLowerCase())
								)).count();
				
				wait.until(ExpectedConditions.visibilityOf(jobTitleLink));
				if(countSkill>3)
				{
					//click on job title link for apply job
					jobTitleLink.click();
					Thread.sleep(1000);
					WindowHandle.switchToNewWindow(driver);
					//check keyskill selected 
					boolean flag=checkSkillsRedioButton();
					Thread.sleep(1000);
					if(flag)
					{
						clickOnApplyBtn();
						boolean verifyChatBot=verifyChatbotContainer();
						if(verifyChatBot)
						{
							handleQuestions();
						}
						else 
						{
							logUtils.success("Successfully apply job.");
						}
					}
					
					
				}
				else 
				{
					continue;
				}
				 
				
			}
		} 
		catch (Exception e)
		{
			throw new customeException("does not apply");
		}
			
	}
	
	/**
	 * Check keySkill
	 * @return
	 * @throws customeException
	 */
	private boolean checkSkillsRedioButton() throws customeException
	{
		boolean flag=false;
		try
		{
			
			WebElement keySkillsRadioBtn=driver.findElement(By.xpath("//span[contains(text(),'Keyskills')]/parent::div/i"));
			ActionsMethods.ScrollIntoView(keySkillsRadioBtn,driver);
			if(keySkillsRadioBtn.getAttribute("class").contains("ni-icon-check_circle"))
			{
				flag=true;
			}
		} 
		catch (Exception e) 
		{
			throw new customeException("keySkill does not found:"+e.getMessage());
		}
		return flag;
	}
	
	/**
	 * click on Apply button
	 * @return
	 * @throws customeException
	 */
	private boolean clickOnApplyBtn() throws customeException
	{
		boolean flag=false;
		try 
		{
			ActionsMethods.ScrollIntoView(applyButton,driver);
			Thread.sleep(1000);
			if(applyButton.isDisplayed() && applyButton.isEnabled())
			{
				ActionsMethods.actionclicktoElement(driver,applyButton);
				flag=true;
			}
		} 
		catch (Exception e) 
		{
			throw new customeException("unable to click on Apply button: "+e.getMessage());
		}
		return flag;
	}
	
	private boolean verifyChatbotContainer()
	{
		if(chatBotContainer.isDisplayed())
		{
			return true;
		}
		return false;
	}
	
	private void handleQuestions()
	{
		try
		{
			if(skipQuestion.isDisplayed() && skipQuestion.isEnabled())
			{
				skipQuestion.click();
			}
		} 
		catch (Exception e) 
		{
			
		}
	}
}
