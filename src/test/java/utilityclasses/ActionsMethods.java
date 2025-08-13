package utilityclasses;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ActionsMethods 
{
	
	private static Actions  action;
	private static Select select;
	private static JavascriptExecutor js;
	private static WebDriver driver;
 
	public ActionsMethods(WebDriver driver) 
	{
		this.driver=driver;
		action=new Actions(driver);
		js=(JavascriptExecutor) driver;
	}

	
	
	public static boolean actionmovetoElement(WebDriver driver,WebElement element)
	{
		if(driver!=null)
		{
			System.out.println(element.getText());
			action=new Actions(driver);
			action.moveToElement(element).build().perform();
			return true;
		}
		else
		{
			logUtils.error("Getting an null driver while perform actions class method..");
			return false;
		}
	}
	
	public static boolean actionclicktoElement(WebDriver driver,WebElement element)
	{
		if(driver!=null)
		{
			action=new Actions(driver);
			action.click(element).build().perform();
			return true;
		}
		else
		{
			logUtils.error("Getting an null driver while perform actions class method..");
			return false;
		}
	}
	
	public static void elementClick(WebElement element)
	{
		element.click();
	}
	
	public static void ScrollIntoView(WebElement element,WebDriver driver)
	{
		 JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
	}
	
	
}
