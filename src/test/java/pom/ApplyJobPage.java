package pom;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilityclasses.ActionsMethods;
import utilityclasses.ExtentReport;
import utilityclasses.WaitUtil;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class ApplyJobPage 
{

    private WebDriver driver;
    
    //constructor
    ApplyJobPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }


    //private web elements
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

    @FindBy(xpath="//div[contains(@class,'styles_MS')][2]/i[@class]")
    private WebElement checkKeySkillsRadioBtn;

    @FindBy(xpath="//div[contains(@class,'styles_MS')]/span[text()]")
    private List<WebElement> checkAllSkillsTextName;




    //initialize the web elements


    public boolean checkSkillsRadioBtn() throws customeException
    {
        boolean isSelectedKeySkill=false;
        boolean isSelectedWorkExperience=false;
        try
        {
            WaitUtil.waitForElementVisibility(driver,checkAllSkillsTextName.get(0),3);
            if(checkAllSkillsTextName.size()>0)
            {
                for(WebElement skillName:checkAllSkillsTextName)
                {
                    if(skillName.getText().contains("Keyskills") || skillName.getText().contains("Work Experience"))
                    {
                       WebElement radioBtnKeySkills=driver.findElement(By.xpath("//div[contains(@class,'styles_MS')][2]/i[@class]"));
                       WebElement radioBtnWorkExperience=driver.findElement(By.xpath("//div[contains(@class,'styles_MS')][4]/i[@class]"));
                    
                       String checkKeySkillsSelected=radioBtnKeySkills.getAttribute("class");
                       String checkWorkbtnSelected=radioBtnWorkExperience.getAttribute("class");

                       if(checkKeySkillsSelected.contains("check") || checkKeySkillsSelected.contains("select"))
                       {
                            isSelectedKeySkill=true;
                       }
                       else if(checkWorkbtnSelected.contains("check") || checkWorkbtnSelected.contains("check"))
                       {
                            isSelectedWorkExperience=true;
                       }

                    }
                }

            }
            if(isSelectedKeySkill==true && isSelectedWorkExperience==true)
            {
                return true;
            }
            else{
                return false;
            }
        }
        catch(Exception e)
        {
            logUtils.error("Unable to check Skills Radio Button");
            ExtentReport.fail("Unable to check Skills Radio Button");
            throw new customeException("Unable to check Skills Radio Button");
        }
    }

    //click on apply button
    public boolean clickOnApplyButton() throws customeException
    {
        try
        {   

            WaitUtil.waitForElementToBeClickable(driver,applyButton,2);
            if(applyButton.isDisplayed() && applyButton.getText().contains("Apply"))
            {
                ActionsMethods.elementClick(applyButton);
                logUtils.info("Successfully apply on Apply button");
                ExtentReport.info("Successfully apply on Apply button");
                return true;
            }
            else
            {
                logUtils.info("Apply by using company site");
                ExtentReport.info("Apply by using company site");
                return false;
            }
        }
        catch(Exception e)
        {
            logUtils.error("Unable to Click on Apply button");
            ExtentReport.fail("Unable to Click on Apply button");
            throw new customeException("Unable to Click on Apply button");
        }
    }
	
    //verify the chatbot is displayed or not
    public boolean handleChatBot() throws customeException
    {
        try
        {
            WaitUtil.waitForElementVisibility(driver,chatBotContainer,3);
            if(chatBotContainer.isDisplayed())
            {
                logUtils.info("ChatBot is displayed");
                ExtentReport.info("ChatBot is displayed");
                return true;
            }
            else
            {
                logUtils.info("ChatBot is not displayed");
                ExtentReport.info("ChatBot is not displayed");
                return  false;
            }
        }
        catch(Exception e)
        {
            logUtils.error("Unable to handle ChatBot");
            ExtentReport.fail("Unable to handle ChatBot");
            throw new customeException("Unable to handle ChatBot");
        }
    }

    //close the chatbot
    public boolean closeChatBot() throws customeException
    {
        try
        {
            WaitUtil.waitForElementToBeClickable(driver,closeChatBot,2);
            if(closeChatBot.isDisplayed() && closeChatBot.isEnabled())
            {
                ActionsMethods.elementClick(closeChatBot);
                logUtils.info("Successfully close ChatBot");
                ExtentReport.info("Successfully close ChatBot");
                return true;
            }
            else
            {
                logUtils.info("ChatBot is not displayed or Enabled");
                ExtentReport.info("ChatBot is not displayed or Enabled");
                return false;
            }
        }
        catch(Exception e)
        {
            logUtils.error("Unable to close ChatBot");
            ExtentReport.fail("Unable to close ChatBot");
            throw new customeException("Unable to close ChatBot");
        }
    }
    

    
}
