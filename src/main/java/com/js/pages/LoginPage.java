package com.js.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.js.Base.BasePage;
import utility.WaitHelper;



public class LoginPage extends BasePage{
	
	private WebDriver driver; 
	
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
		
	}
	
	// identifying elements 
	
	private By username= By.xpath("//input[@id='signin-username']");
	private By password= By.xpath("//input[@id='signin-password']");
	private By LoginBtn= By.cssSelector("button[id='loginBtn']");
	
	
	// Method 
	public void enterUserName(String username) {
		WaitHelper.WaitForElementVisible(driver, this.username, 5);
		BasePage.Loggs(username);
		driver.findElement(LoginBtn).sendKeys(username);
		
	}
	
	public void enterPassword(String password) {
		WaitHelper.WaitForElementVisible(driver, this.password, 5);
		driver.findElement(LoginBtn).sendKeys(password);
	}
	
	public void clickOnSignUp() {
		WaitHelper.WaitForElemenentToBeClickable(driver, LoginBtn, 5);
		driver.findElement(LoginBtn).click();

	}
	
	public void Login(String username,String password) {
		driver.findElement(this.username).sendKeys(username);
		driver.findElement(this.password).sendKeys(password);
		driver.findElement(this.LoginBtn).click();
	}
	
	
	
	
	
	
	
	

}
