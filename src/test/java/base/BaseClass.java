package base;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page.HomePage;
import page.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	public HomePage hp;
	public LoginPage lp;
	
@BeforeTest
public void setup() {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	driver=new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://keralaproperty.in/");
	
}
@BeforeMethod
public void methd(Method method) {
	lp=new LoginPage(driver);
	hp=new HomePage(driver);
}
	
@AfterTest
public void teardown() {
	driver.quit();
}
	
	
	
	
	

}
