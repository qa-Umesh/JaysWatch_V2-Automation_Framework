package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;
import utility.LoginService;

import static utility.ConfigReader.*;



public  class BaseTest {
	
	public static  WebDriver driver;
	Logger logger= LogManager.getLogger(BaseTest.class);
	
	@BeforeMethod
	public void setBrowser() {
		
		DriverFactory.initDriver(getBrowserName());
	    driver=DriverFactory.getDriver();
		logger.info("Browser opened: "+DriverFactory.getDriver());
		logger.info("Opening the URL.."+ DriverFactory.getDriver());
		DriverFactory.getDriver().get(getURL());
		logger.info("Browser is set to FullScreen");
	    driver.manage().window().fullscreen();
	    LoginService loginService= new LoginService();
	    logger.info("Logged in into the System.. ");
	    loginService.login(driver);
	}
	
	@AfterMethod
	public void tearDown() {
		logger.info("Browser is closing");
		driver.quit();
	}
}
