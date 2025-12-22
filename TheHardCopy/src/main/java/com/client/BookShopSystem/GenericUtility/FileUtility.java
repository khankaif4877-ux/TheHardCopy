package com.client.BookShopSystem.GenericUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	public static String path = "src/main/resources/Test Data/CommonData.properties";

	public String getDataFromProperty(String key) {

		String value = null;

		try {
			FileInputStream fis = new FileInputStream(path);
			Properties p = new Properties();
			p.load(fis);
			value = p.getProperty(key);
			fis.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;
	}


}
