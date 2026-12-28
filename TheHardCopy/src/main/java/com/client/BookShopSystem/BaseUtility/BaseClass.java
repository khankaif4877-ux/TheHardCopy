package com.client.BookShopSystem.BaseUtility;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass extends MasterBaseClass {
	
	@BeforeMethod(alwaysRun = true)
	public void beforeMethodConfigMethod() {
		System.out.println("method level configuration start");
		String userName = futils.getDataFromProperty("username");
		String password = futils.getDataFromProperty("password");
		lp.login(userName, password);
	}

	@AfterMethod(alwaysRun = true)
	public void afterMethodConfigMethod() {
//		hp.logOut();
		System.out.println("user LogOut...");
		System.out.println("Master");
		System.out.println("feature one");


	}
	
	

}
