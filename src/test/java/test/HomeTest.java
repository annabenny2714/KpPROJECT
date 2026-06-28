package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class HomeTest extends BaseClass{

	@Test(priority=1)
	public void urlverification() {
	String url= driver.getCurrentUrl();
	System.out.println("HOME --- URL OF THE SITE IS ="+url);

	}
	@Test(priority=2)
	public void tittleverification() {
	String Title=hp.gettitle();
	System.out.println("Title is"+Title);
	Assert.assertTrue(Title.contains("KERALA REAL ESTATE WEBSITE"));
	}
	@Test(priority=3)
	public void viewbuttondisplayed() {
	Assert.assertTrue(hp.viewbuttondisplay());
	System.out.println("View button is displayed");
	}
	@Test(priority=4)
	public void loginbutton() {
	hp.clickloginbutton();
	String url= driver.getCurrentUrl();
	System.out.println("Login Button Click URL OF THE SITE IS ="+url);
	Assert.assertTrue(url.contains("login"));
	}
	}
	

