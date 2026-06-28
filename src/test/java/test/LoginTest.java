package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class LoginTest extends BaseClass{
	@Test(priority=1)
	public void urlverification() {
	String url= driver.getCurrentUrl();
	Assert.assertTrue(url.contains("login"));
	System.out.println("Before Login TEST URL OF THE SITE IS ="+url);

	}
	@Test(priority=2)
	public void tittleverification() {
	String Title=lp.gettitle();
	System.out.println("Title is"+Title);
	Assert.assertTrue(Title.contains("Are you a Registered User ?"));
	}
	
	@Test(priority=3)
	public void loginbutton() throws InterruptedException {
	lp.clicklogin("Annabenny345@gmail.com","Anna@1234");
	String url= driver.getCurrentUrl();
	System.out.println("After Login URL OF THE SITE IS ="+url);
	Assert.assertTrue(url.contains("myhome"));
	}
	}

