package Durgesh.TestComponents;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Durgesh.resources.ExtentsReportsNG;

//import org.testng.ITestListener;

public class Listeners extends BaseTest implements ITestListener{
	
	ExtentTest test;
	ExtentReports extent =ExtentsReportsNG.getReportObject();
	
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Status is pass");
		
	}
	
//	@Override
//	public void onTestFailure(ITestResult result) {
//		test.fail(result.getThrowable());
//		
//		String filePAth = null;
//		
//		try {
//			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
//					.get(result.getInstance());
//		} catch (Exception e1) {
//			
//			e1.printStackTrace();
//		
//		try {
//			filePAth = getScreenShot(result.getMethod().getMethodName(), driver);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		test.addScreenCaptureFromPath(filePAth, result.getMethod().getMethodName());}
//		
//	}
	
	@Override
	public void onTestFailure(ITestResult result) {
	    test.fail(result.getThrowable());

	    try {
	        driver = (WebDriver) result.getTestClass().getRealClass()
	                .getField("driver").get(result.getInstance());

	        String filePath = getScreenShot(result.getMethod().getMethodName(), driver);
	        test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
		
		
	}
	
	
	

}
