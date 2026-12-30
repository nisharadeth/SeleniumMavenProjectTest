package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowsers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//System.setProperty("webdriver.com.driver", "path to driver");
    //WebDriver driver =new ChromeDriver();
    //WebDriver driver =new FirefoxDriver();
		WebDriver driver=new EdgeDriver();
    driver.get("https://www.google.com/");
	}

}
