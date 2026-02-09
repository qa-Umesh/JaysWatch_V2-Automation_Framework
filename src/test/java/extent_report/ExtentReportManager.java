package extent_report;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {
	
	private static ExtentSparkReporter htmlReport;
	private static ExtentReports report;
	private static ExtentTest test;
	
	
	public static ExtentReports getReport() {
		
		String TimeStamp=new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss").format(new Date());  // timeStamp to attach with report 
		String ReportName="JaysWatch_Report_"+TimeStamp+".html";     // Report Name
			
		htmlReport= new ExtentSparkReporter(System.getProperty("user.dir")+File.separator+"Reports"+File.separator+ReportName);  
		
		report= new ExtentReports();
		report.attachReporter(htmlReport);
		
		// set System information 
		report.setSystemInfo("Enfiroment", "QA");
		report.setSystemInfo("Operating System ", "MacOS");
		report.setSystemInfo("user", "umesh");
		report.setSystemInfo("Machine", "MacBook Pro");
		report.setSystemInfo("Execution Time", new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date()));
		
		// Configuration to change look and feel 
		htmlReport.config().setDocumentTitle("Jays Watch Admin V2 | Automation Test Report");
		htmlReport.config().setTheme(Theme.DARK);
		htmlReport.config().setTimeStampFormat("yyyy-MM-dd HH-mm-ss");
		
		return report;
	}

}
