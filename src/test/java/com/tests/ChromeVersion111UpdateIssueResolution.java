package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeVersion111UpdateIssueResolution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//To remove 403 Error if your Chrome Browser not up to date, then run below 2 lines of code.
		ChromeOptions chromeOptions=new ChromeOptions();
		chromeOptions.addArguments("--remote-allow-origins=*");
WebDriver driver=new ChromeDriver(chromeOptions);
driver.get("https://www.saucedemo.com");
driver.manage().window().maximize();
System.out.println("Title is"+driver.getTitle());
	}

}
