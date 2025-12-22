package com.client.BookShopSystem.ListenerUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.client.BookShopSystem.GenericUtility.SafeObject;

public class ListenerUtility implements ISuiteListener, ITestListener {
	ExtentReports report;
	ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		ISuiteListener.super.onStart(suite);
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("The Hard copy");
		spark.config().setReportName("The Hard Copy");
		spark.config().setTheme(Theme.STANDARD);
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", System.getProperty("Os"));

	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
		SafeObject.getTest().log(Status.INFO, "Execution Finished");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		String name = result.getMethod().getMethodName();
		test = report.createTest(name);
		SafeObject.setTest(test);//store in threade local
		SafeObject.getTest().log(Status.INFO, "Execution Start");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		SafeObject.getTest().log(Status.PASS, "Test pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		TakesScreenshot ss = (TakesScreenshot)SafeObject.getDriver();
		String screenshotAs = ss.getScreenshotAs(OutputType.BASE64);
		SafeObject.getTest().log(Status.FAIL, "Test fail");
		SafeObject.getTest().addScreenCaptureFromBase64String(screenshotAs);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
		SafeObject.getTest().log(Status.SKIP, "Test skip");
	}

}
