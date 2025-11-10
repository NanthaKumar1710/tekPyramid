package com.spotify.genericUtility.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {

	/**
	 * 
	 * This method is used to get the data from properties File
	 * 
	 * @param key
	 * @return
	 * @throws Throwable
	 */
	public String getDataFromPropertiesFile(String key) throws Throwable {

		FileInputStream fis = new FileInputStream("./src/test/resources/CommonDataFiles/commonData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String data = prop.getProperty(key);
		return data;

	}
}
