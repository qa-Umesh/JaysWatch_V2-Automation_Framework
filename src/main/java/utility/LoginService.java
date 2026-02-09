package utility;

import org.openqa.selenium.WebDriver;

import com.js.pages.LoginPage;

public class LoginService {
	
	public void login(WebDriver driver) {
		LoginPage loginPage= new LoginPage(driver);
		loginPage.Login(ConfigReader.getUsername(),ConfigReader.getPassword());
	}

}
