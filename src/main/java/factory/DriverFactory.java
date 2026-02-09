package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	
	
	private static ThreadLocal<WebDriver> driver= new ThreadLocal<>();

	private DriverFactory(){
		// to prevent object creation
	}
	
	public static void initDriver(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			driver.set(new ChromeDriver());
		}
		if(browser.equalsIgnoreCase("firefox")) {
			driver.set(new FirefoxDriver());
		}
	}
	
	public static WebDriver getDriver(){
		return driver.get();
	}
	
	public static void quite() {
		driver.get().quit();
		driver.remove();
	}
	
	

}
