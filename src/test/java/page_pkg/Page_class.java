package page_pkg;

import java.io.File;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Page_class {
WebDriver driver;

public Page_class(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements( driver, this);
	
}
@FindBy(xpath="//*[@id=\"username\"]")WebElement username;
@FindBy(xpath="//*[@id=\"password\"]")WebElement password;
@FindBy(xpath="//*[@id=\"submit\"]")WebElement submitbutton;

public void loginmthd(String un, String pwd) {
	username.sendKeys(un);
	password.sendKeys(pwd);
	submitbutton.click();
	
	String actual = driver.getTitle();
    String expected = "Logged In Sucessfully";
    Assert.assertEquals(actual, expected, "Login Failed");

    File s= ((TakesScreenshot)driver). getScreenshotAs (OutputType.FILE);
    FileHandler.copy(s, new File("C:\\Users\\HP\\OneDrive\\Desktop\\New screenshot"));
    
}
}
