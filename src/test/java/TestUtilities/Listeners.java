package TestUtilities;

import java.io.IOException;
import java.rmi.server.LoaderHandler;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import TestHelperForFlight.BaseTestForFlight;


public class Listeners extends BaseTestForFlight implements ITestListener{
	
	ExtentReports extentReports = ExtentReporterClass.getExtentReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTesThreadLocal = new ThreadLocal<ExtentTest>();

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		test = extentReports.createTest(result.getMethod().getMethodName());
		extentTesThreadLocal.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		extentTesThreadLocal.get().log(Status.PASS, result.getMethod().getMethodName()+"Is Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		extentTesThreadLocal.get().log(Status.FAIL, result.getMethod().getMethodName()+"Is Failed");
		extentTesThreadLocal.get().fail(result.getThrowable());
		
		
		try {
			driver = (WebDriver) result.getMethod().getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			String pathString = getScreenshot(result.getMethod().getMethodName(), driver);
			extentTesThreadLocal.get().addScreenCaptureFromPath(pathString);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
		extentTesThreadLocal.get().log(Status.SKIP, result.getMethod().getMethodName()+"Is Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
		extentReports.flush();
	}
	
	

}
