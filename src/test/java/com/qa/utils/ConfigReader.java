package com.qa.utils;

import java.util.*;
import java.io.*;

public class ConfigReader {

	static Properties prop;

	static {

		try {
			FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
			prop = new Properties();
			prop.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static String getBrowser() {
		return prop.getProperty("browser");
	}

	public static String getUrl() {
		return prop.getProperty("url");
	}

	public static String getUserName() {
		return prop.getProperty("username");
	}

	public static String getPassword() {
		return prop.getProperty("password");
	}

}
