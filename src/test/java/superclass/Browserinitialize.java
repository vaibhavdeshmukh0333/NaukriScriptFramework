package superclass;

import java.time.Duration;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class Browserinitialize
{
	public static WebDriver driver;
	
	
	public static WebDriver browserSetUp(String broswerName) throws customeException
	{
		try
		{
			if(broswerName.equalsIgnoreCase("chrome"))
			{
				System.out.println("inside chrome");
				 DesiredCapabilities d = new DesiredCapabilities();
		         d.setBrowserName("Chrome"); // Set the browser name as Chrome
		         d.setPlatform(Platform.WINDOWS); // Set platform to Windows
		         d.setCapability("unexpectedAlertBehaviour", "ignore"); // Ignore unexpected alerts


				ChromeOptions option=new ChromeOptions();
				option.addArguments("--incognito"); // Open browser in incognito mode
				option.addArguments("--start-maximized"); // Maximize the browser window
				option.setAcceptInsecureCerts(true); // Handle SSL certificates
				option.setPageLoadStrategy(PageLoadStrategy.NORMAL); // Set page load strategy
				option.addArguments("--headless=new"); // Headless mode (modern Chrome
				
				
				
				option.merge(d);
				

				WebDriverManager.chromedriver().setup();
				driver=new ChromeDriver();
				logUtils.info("SuccessFully launch Chrome browser..");
			}
			else if(broswerName.equalsIgnoreCase("edge"))
			{
				DesiredCapabilities d = new DesiredCapabilities();
		         d.setBrowserName("edge"); // Set the browser name as Chrome
		         d.setPlatform(Platform.WINDOWS); // Set platform to Windows
		         d.setCapability("unexpectedAlertBehaviour", "ignore"); // Ignore unexpected alerts


				EdgeOptions option=new EdgeOptions();
				option.addArguments("--headless=new"); // Headless mode (modern Chrome
				option.addArguments("--InPrivate"); // Open browser in incognito mode
				option.addArguments("--start-maximized"); // Maximize the browser window
				option.setAcceptInsecureCerts(true); // Handle SSL certificates
				option.setPageLoadStrategy(PageLoadStrategy.NORMAL); // Set page load strategy
				
		        // Merge DesiredCapabilities with ChromeOptions
				option.merge(d);
			    WebDriverManager.edgedriver().setup();
				driver=new EdgeDriver();
				logUtils.info("successFully Launch Edge Browser..");
			}
			else if(broswerName.contains("firefox"))
			{
				DesiredCapabilities d=new DesiredCapabilities();
				d.setBrowserName("FireFox");
				d.setPlatform(Platform.WIN10);
				FirefoxOptions option=new FirefoxOptions();
				option.setAcceptInsecureCerts(true);
				option.addArguments("--New private window");
				option.addArguments("--start-maximized");
				option.setPageLoadStrategy(PageLoadStrategy.NORMAL);
				
				option.merge(d);
				
				WebDriverManager.firefoxdriver().setup();
				driver=new FirefoxDriver();
				logUtils.info("successFully Launch Firefox Browser..");
			}
			else
			{
				logUtils.info("browser name is not found..");
				throw new customeException("browser name is not found..");
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			return driver;
		}
		catch (Exception e) {
			logUtils.error("unable to launch browser. Getting an exception: "+e.getMessage());
			throw new customeException("unable to launch browser. Getting an exception: "+e.getMessage());
		}
	}
	
	
	public static void tearDownBrowser()
	{
		if(driver!=null)
		{
			driver.quit();
			logUtils.info("browser Quit Successfully..");
		}
	}
}
