package test;

import org.testng.annotations.Test;

import com.js.pages.LoginPage;

import base.BaseTest;
import junit.framework.Assert;
import utility.ConfigReader;

public class FirstTest extends BaseTest{
 
	@Test(description = "This test is for login check and get the title of the page ")
	public void Login() {
//		LoginPage login = new LoginPage(driver);
//		login.enterPassword(ConfigReader.getUsername());
//		login.enterPassword(ConfigReader.getPassword());
//		login.clickOnSignUp();
		System.out.println("Title of the page- "+driver.getTitle());
		Assert.fail();
	}
	
	

}
