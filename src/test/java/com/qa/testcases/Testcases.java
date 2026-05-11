package com.qa.testcases;

import org.testng.annotations.Test;

import com.qa.utils.ConfigReader;

public class Testcases {
	
	@Test
	public void TC1() {
		System.out.println(ConfigReader.getBrowser());
		System.out.println(ConfigReader.getUrl());
		System.out.println(ConfigReader.getUserName());
		System.out.println(ConfigReader.getPassword());
	}

}
