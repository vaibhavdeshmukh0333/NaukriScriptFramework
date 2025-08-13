package utilityclasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil 
{
	
	static WebDriverWait wait;
	WebDriver driver;
	
	public WaitUtil(WebDriver driver)
	{
		this.driver=driver;
	}
	
	/**
     * Waits for the visibility of a specific element.
     * @param driver The WebDriver instance.
     * @param element The WebElement to wait for.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForElementVisibility(WebDriver driver, WebElement element, int timeout) 
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    
   
    /**
     * Waits for the visibility of an element located by a specific locator.
     * @param driver The WebDriver instance.
     * @param locator The locator type (id, name, xpath, etc.).
     * @param locatorValue The value of the locator.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForElementVisibility(WebDriver driver, String locator, String locatorValue, int timeout)
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        switch (locator.toLowerCase()) 
        {
            case "id":
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locatorValue)));
                break;
            case "name":
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(locatorValue)));
                break;
            case "xpath":
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));
                break;
            case "tagName":
            	wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName(locatorValue)));
            default:
                System.out.println("Invalid locator type. Please use 'id', 'name', or 'xpath'.");
        }
    }

    /**
     * Waits for the presence of an alert on the page.
     * @param driver The WebDriver instance.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForAlert(WebDriver driver, int timeout) 
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Waits for a frame to be available and switches to it.
     * @param driver The WebDriver instance.
     * @param timeout The timeout duration in seconds.
     * @param frameElement The WebElement representing the frame.
     */
    public static void waitForFrameAndSwitchToIt(WebDriver driver, int timeout, WebElement frameElement)
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
    } 
    
    
    /**
     * Waits for an element to be clickable (i.e., visible and enabled).
     * @param driver The WebDriver instance.
     * @param element The WebElement to wait for.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForElementToBeClickable(WebDriver driver, WebElement element, int timeout) 
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits for an element (e.g., checkbox or radio button) to be selected.
     * @param driver The WebDriver instance.
     * @param element The WebElement to check if it is selected.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForElementToBeSelected(WebDriver driver, WebElement element, int timeout) 
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeSelected(element));
    }

    /**
     * Waits for an element to contain the expected text.
     * @param driver The WebDriver instance.
     * @param element The WebElement to check the text of.
     * @param expectedText The expected text to be present in the element.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForElementToContainText(WebDriver driver, WebElement element, String expectedText, int timeout)
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
    }

    /**
     * Waits for an element to be removed from the DOM (i.e., to be stale).
     * @param driver The WebDriver instance.
     * @param element The WebElement to check for staleness.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForElementToBeStale(WebDriver driver, WebElement element, int timeout) 
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    /**
     * Waits for the page title to match the expected title.
     * @param driver The WebDriver instance.
     * @param expectedTitle The expected page title.
     * @param timeout The timeout duration in seconds.
     */
    public static void waitForTitleToBe(WebDriver driver, String expectedTitle, int timeout) 
    {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.titleIs(expectedTitle));
    }
    
    public static void waitForUrl(WebDriver driver, String expectedUrl,int timeout)
    {
    	wait=new WebDriverWait(driver,Duration.ofSeconds(timeout));
    	wait.until(ExpectedConditions.urlToBe(expectedUrl));
    }

    public static void waitForTextToBePresentInElement(WebDriver driver, WebElement element, String expectedText, int timeout)
    {
    	wait=new WebDriverWait(driver,Duration.ofSeconds(timeout));
    	wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));
    }
}
