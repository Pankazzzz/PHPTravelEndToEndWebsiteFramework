package TestUtilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporterClass {
	
	
	public static ExtentReports getExtentReportObject()
	{
		String filePathString = System.getProperty("user.dir")+"/ExtentReports/index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(filePathString);
		reporter.config().setDocumentTitle("TravelReport");
		reporter.config().setReportName("ExtentRepo");
		reporter.config().setTheme(Theme.DARK);
		
		ExtentReports extentReporter = new ExtentReports();
		extentReporter.attachReporter(reporter);
		extentReporter.setSystemInfo("Tester", "Pankaj");
		return extentReporter;
	}

}
