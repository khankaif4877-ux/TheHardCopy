package com.client.BookShopSystem.GenericUtility;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class SafeObject {

	private static ThreadLocal<WebDriver> driverthis = new ThreadLocal<WebDriver>();
	private static ThreadLocal<ExtentTest> testthis = new ThreadLocal<ExtentTest>();

	public static void setDriver(WebDriver driver) {
		driverthis.set(driver);
	}

	public static WebDriver getDriver() {
		return driverthis.get();
	}

	public static void setTest(ExtentTest test) {
		testthis.set(test);
	}

	public static ExtentTest getTest() {
		return testthis.get();
	}
	public static void removerDriver() {
		driverthis.remove();
		
	}
}
