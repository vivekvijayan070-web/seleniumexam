package base_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pkg.Page_class;

public class Base_class {
public static WebDriver driver;
public Page_class Page_classobj;


@BeforeTest
public  void browsersetup() {
driver=new ChromeDriver();
driver.get("https://practicetestautomation.com/practice-test-login/");
driver.manage().window().maximize();

}
@BeforeMethod
public void meth() {
	Page_classobj = new Page_class(driver);
}
}