package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.Sleeper;


public class BrowserIncognitoMode {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		BrowserIncognitoMode incognito=new BrowserIncognitoMode();
		incognito.incognitoChrome();
		Thread.sleep(2000);
		driver.get("http://saucedemo.com");
		driver.manage().window().maximize();
		System.out.println("Website Title for Chrome is:"+driver.getTitle());
		System.out.println("Website URL for Chrome is:"+driver.getCurrentUrl());
		
		incognito.incognitoFireFox();
		driver.get("https://www.saucedemo.com");
		System.out.println("WebSite Title for Firefox is"+driver.getTitle());
		System.out.println("WebsiteURL for FireFox is:"+driver.getCurrentUrl());
		
		incognito.incognitoEdge();
		driver.get("https://www.saucedemo.com/");
		System.out.println("Website Title for Edge is:"+ driver.getTitle());
		System.out.println("Website Url for Edge is"+ driver.getCurrentUrl());
	}
	
	public void incognitoChrome()
	{
		ChromeOptions chromeOptions= new ChromeOptions();
		chromeOptions.addArguments("--incognito");
		 driver=new ChromeDriver(chromeOptions);
	}
	
	public void incognitoFireFox()
	{
	FirefoxOptions firefoxOptions=new FirefoxOptions();
	firefoxOptions.addArguments("-private");
	driver= new FirefoxDriver(firefoxOptions);
	
	}
	
	public void incognitoEdge()
	{
		EdgeOptions edgeOptions=new EdgeOptions();
		edgeOptions.addArguments("InPrivate");
		System.setProperty("SE_MSEDGEDRIVER_MIRROR_URL", "https://msedgedriver.microsoft.com");
		driver=new EdgeDriver(edgeOptions);
		
		
	}

}
