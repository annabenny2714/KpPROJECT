package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	//Username
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement username;
	//password
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement password;
	
	//click login
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")
	WebElement clicklogin;
	 
	@FindBy(xpath="/html/body/div[3]/div/div/div/div[1]/h4")
	WebElement title;
	
	public LoginPage(WebDriver driver) {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);	 
	}
    
	public String gettitle() {
		return title.getText();
	}
	public void clicklogin(String name,String passwd) throws InterruptedException{
	username.clear();
	username.sendKeys(name);
	password.clear();
	password.sendKeys(passwd);
	clicklogin.click();
	Thread.sleep(3000);
	}
	
	}



