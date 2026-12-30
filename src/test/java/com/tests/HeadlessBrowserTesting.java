package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;


public class HeadlessBrowserTesting {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HeadlessBrowserTesting headless=new HeadlessBrowserTesting();
		headless.headlessChrome();
		driver.get("http://saucedemo.com");
		System.out.println("Website Title is:"+driver.getTitle());
		System.out.println("Website URL is:"+driver.getCurrentUrl());
		
		headless.headlessFireFox();
		driver.get("https://www.saucedemo.com");
		System.out.println("WebSite Title for Firefox is"+driver.getTitle());
		System.out.println("WebsiteURL for FireFox is:"+driver.getCurrentUrl());
		
		headless.headlessEdge();
		driver.get("https://www.saucedemo.com/");
		System.out.println("Website Title for Edge is:"+ driver.getTitle());
		System.out.println("Website Url for Edge is"+ driver.getCurrentUrl());
	}
	
	public void headlessChrome()
	{
		ChromeOptions chromeOptions= new ChromeOptions();
		chromeOptions.addArguments("--headless=new");
		 driver=new ChromeDriver(chromeOptions);
	}
	
	public void headlessFireFox()
	{
	FirefoxOptions firefoxOptions=new FirefoxOptions();
	firefoxOptions.addArguments("--headless=new");
	driver= new FirefoxDriver(firefoxOptions);
	
	}
	
	public void headlessEdge()
	{
		EdgeOptions edgeOptions=new EdgeOptions();
		edgeOptions.addArguments("--headless=new");
		System.setProperty("SE_MSEDGEDRIVER_MIRROR_URL", "https://msedgedriver.microsoft.com");
		driver=new EdgeDriver(edgeOptions);
		
		
	}

}
