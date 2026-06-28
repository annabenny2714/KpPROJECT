package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	@FindBy(xpath="/html/body/header/div[2]/div/div[1]/h2")
	WebElement pagetitle;
	
	@FindBy(xpath="/html/body/header/div[1]/div/a[1]")
	WebElement clicllogin;
	
	@FindBy(xpath="//*[@id=\"carousel\"]/div/div/div/div/div/div/div/a")
	WebElement viewbutton;

	public HomePage(WebDriver driver) {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);	 
	}
    
	public String gettitle() {
		return pagetitle.getText();
	}
	public boolean viewbuttondisplay(){
		return viewbutton.isDisplayed();
	}
	public void clickloginbutton() {
		clicllogin.click();
	}
}
