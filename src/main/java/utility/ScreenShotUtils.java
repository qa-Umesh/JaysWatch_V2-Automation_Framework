package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public abstract class ScreenShotUtils {
	
	
	public static String captureScreenshot(WebDriver driver, String testName) {
		
		
		if(driver==null) {
			throw new RuntimeException("Driver is Null. ScreenShort not capture");
		}
		
		String TimeStamp=new SimpleDateFormat("yyyy-MM-dd_HH-mm_ss").format(new Date());
		String ReportName=testName+TimeStamp+".png";
		String screenShotPath=System.getProperty("user.dir")+File.separator+"ScreenShots"+File.separator+ReportName;
		
		
		TakesScreenshot screenshot=(TakesScreenshot)driver;
		File source=screenshot.getScreenshotAs(OutputType.FILE);
		File dest=new File(screenShotPath);
		
		try {
			FileUtils.copyFile(source, dest);
		} catch (IOException e) {
			throw new RuntimeException("File not found ");

		}
		return screenShotPath;
		
	}

}
