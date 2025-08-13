package utilityclasses;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class screenShot 
{
	private static TakesScreenshot t;
	private static WebDriver driver;
	
	 public static String captureBase64Screenshot(WebDriver driver) 
	 {
	      try 
	      {
	            TakesScreenshot t = (TakesScreenshot) driver;
	            String base64Screenshot = t.getScreenshotAs(OutputType.BASE64);
	            return "data:image/png;base64," + base64Screenshot;
	      }
	      catch (Exception e) 
	      {
	            System.out.println("Screenshot capture failed: " + e.getMessage());
	            return null;
	        }
	    }
}
