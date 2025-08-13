package superclass;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

import org.apache.log4j.xml.DOMConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.bytebuddy.implementation.bytecode.Throw;
import utilityclasses.DataDriven;
import utilityclasses.ExtentReport;
import utilityclasses.customeException;
import utilityclasses.logUtils;

public class superclass {

	public static WebDriver driver;
	public static String excelpath = "src\\test\\resources\\externalFile\\inputdata.xlsx";
	public static Map<Object, Object> listOfUserData;

	@Before(order = 0)
	public static void setUp() throws customeException 
	{
		 try 
		 {
		        DOMConfigurator.configure("log4j.xml"); //Inialize Log4j 
		        ExtentReport.initializeExtentReport();	//Inialize Extent Report
		        PropertyFileSetup.loadPropertyFile();//load property file 

		        listOfUserData = ManageCredentials.getCredential();  // can throw custom exception

		        String browser = PropertyFileSetup.property.getProperty("browser");
		        driver = Browserinitialize.browserSetUp(browser);
		    } 
		 	catch (customeException ce) 
		 	{
		        ExtentReport.fail("Custom Exception while fetching credentials: " + ce.getMessage());
		        throw ce;
		    }
		 	catch (Exception e) 
		 	{
		        ExtentReport.fail("Unexpected Exception during setup: " + e.getMessage());
		        throw new RuntimeException(e);
		    }

	}

	@Before(order = 1)
	public void beforeScenario(Scenario scenario) 
	{
		ExtentReport.createTest(scenario.getName());
		ExtentReport.info("Scenario Started: " + scenario.getName());
	}

	

	/**
	 * return user credensial
	 * @return
	 */
	public static Map<Object, Object> getUserData()
	{
		return listOfUserData;
	}

	// @After
	public void tearDown() {
		if (driver != null) {

			driver.close();
		}
		ExtentReport.flushReport();
	}

}
