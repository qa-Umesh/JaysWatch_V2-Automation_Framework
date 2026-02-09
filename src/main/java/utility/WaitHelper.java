package utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class WaitHelper {
	
	private static WebDriverWait wait;
	private WaitHelper() {
		// no need to create object 
	}
	
	public static void WaitForElementVisible(WebDriver driver, By locator, int Timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(Timeout));
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			
		} catch (Exception e) {
			throw new RuntimeException("element not visible in expected condition",e);
		}
	}
	
	public static void WaitForElemenentToBeClickable(WebDriver driver, By locator, int Timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(Timeout));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(locator));
		}catch (Exception e) {
			// TODO: handle exception
		}

	}
	
	
	

}
