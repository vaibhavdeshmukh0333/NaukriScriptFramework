package stepdefination;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.LoginPage;
import superclass.PropertyFileSetup;
import superclass.superclass;
import utilityclasses.DataDriven;
import utilityclasses.logUtils;

public class LoginSteps 
{
	
	LoginPage loginpage;
    private WebDriver driver;
    Object[][] obj;
	List<String> list;
	public static int count_row;

    public LoginSteps() throws Exception
    {
        this.driver = superclass.driver;  // get driver from superclass
        loginpage = PageFactory.initElements(driver, LoginPage.class);
        //obj = DataDriven.readData(superclass.excelpath, "LoginCredentials");
		logUtils.info("Login page initialized");
    }

    @Given("user is on login page {string}")
    public void user_is_on_login_page(String url)
    {
        if (!url.isEmpty()) {
            driver.get(url);
            logUtils.info("User is on login page: " + url);
        }
    }

    @When("user Entered username and password")
    public void user_entered_username_and_password() 
    {
    	 try {
             Map<Object,Object> userData = superclass.getUserData();
             if (userData != null && userData.size() >= 3) 
             {
                 String username = String.valueOf(userData.get("username"));// assuming 1 is username
                 String password = String.valueOf(userData.get("password")); // assuming 2 is password

                 if (!username.isEmpty() && !password.isEmpty() && username.contains("@")) {
                     loginpage.enterCredential(username, password);
                     logUtils.info("Login credentials entered for user: " + username);
                 } else {
                     logUtils.error("Invalid username or password format");
                 }
             } else {
                 logUtils.error("User data is missing or incomplete");
             }

         } catch (Exception e) {
             logUtils.error("Error entering credentials: " + e.getMessage());
         }
    }

    @Then("user click on LoginBtn")
    public void user_click_on_login_btn() {
        try {
            loginpage.clickLoginBtn();
            logUtils.info("Clicked on login button");
        } catch (Exception e) {
            logUtils.error("Error clicking login button: " + e.getMessage());
        }
    }
	
}
