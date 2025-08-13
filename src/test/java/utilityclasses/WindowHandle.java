package utilityclasses;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowHandle 
{
	static String parent_id;
	static WebDriver driver;
	static Set<String> allWindows;
	
	
	
	 public static void switchToNewWindow(WebDriver driver) {
	        String parent_id = driver.getWindowHandle();
	        Set<String> allWindows = driver.getWindowHandles();

	        for (String singleWindow : allWindows) {
	            if (!singleWindow.equals(parent_id)) {
	                driver.switchTo().window(singleWindow);
	                System.out.println("Switched to new window/tab: " + driver.getTitle());
	                return; 
	            }
	        }
	        System.out.println("No new window found to switch.");
	    }

	    public static void switchToParentWindow(WebDriver driver) {
	        String parent_id = driver.getWindowHandles().iterator().next();
	        driver.switchTo().window(parent_id);
	        System.out.println("Switched back to parent window");
	    }

	    public static void switchToMainWindow(WebDriver driver) {
	        try {
	            // Get all window handles
	            Set<String> handles = driver.getWindowHandles();
	            // Switch to the first window (main window)
	            driver.switchTo().window(handles.iterator().next());
	        } catch (Exception e) {
	            logUtils.error("Error switching to main window: " + e.getMessage());
	        }
	    }
}
