package listners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import base.BaseTest;
import extent_report.ExtentReportManager;
import utility.ScreenShotUtils;

public class Listner implements ITestListener {

	private ExtentReports report;

	private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	public void onStart(ITestContext context) {
		report = ExtentReportManager.getReport();
		System.out.println("=========== Test Execution Started ===========");

	}

	public void onFinish(ITestContext context) {
		System.out.println("=========== Test Execution Finished ===========");
		report.flush();
	}

	public void onTestStart(ITestResult result) {
		ExtentTest test= report.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, MarkupHelper.createLabel("Test Case Pass: "+result.getName(), ExtentColor.GREEN));
	}

	public void onTestFailure(ITestResult result) {
		extentTest.get().log(Status.FAIL, MarkupHelper.createLabel("Test Case Failed: "+result.getName(), ExtentColor.RED));
		
		// capture Screenshots 
		WebDriver driver=BaseTest.driver;
		if(driver==null) {
			System.out.println("driver is null can't take the Screenshot in onTestFailue method");
		}
		String ScreenShotPath=ScreenShotUtils.captureScreenshot(driver, result.getName());
		extentTest.get().fail("Test Failed"+result.getName());
		if(ScreenShotPath!=null) {
			extentTest.get().addScreenCaptureFromPath(ScreenShotPath);
		}
	}

	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, MarkupHelper.createLabel("Test Case Skipped: "+result.getName(), ExtentColor.YELLOW));
	}
}
