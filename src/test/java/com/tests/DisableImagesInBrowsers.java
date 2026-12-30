package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DisableImagesInBrowsers {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		disableimageschrome();
		Thread.sleep(2000);
		disableimagesfirefox();
		Thread.sleep(2000);
		//driver.close();
	
	}
	
	public static void disableimageschrome() throws InterruptedException
	{
		ChromeOptions chromeOptions=new ChromeOptions();
		Thread.sleep(2000);
		//1st Method
		//chromeOptions.addArguments("--blink-settings=imageEnabled=false");
		//2nd Method
		//These 3 lines are commonly used in Selenium with ChromeOptions to disable image loading in the Chrome browser during automation.
		//Creates a HashMap named prefs.This map stores Chrome browser preference settings as key-value pairs.Adds a Chrome preference to the map.
		//"profile.managed_default_content_settings.images" controls image loading.
		//Values:
//1 = Allow images (default)
//2 = Block images
		//Applies the preferences stored in prefs to the Chrome browser.
		//Selenium launches Chrome with these custom settings.
		Map<String,Object> prefs= new HashMap<String, Object>();
		prefs.put("profile.managed_default_content_settings.images", 2);
		chromeOptions.setExperimentalOption("prefs",prefs);
		Thread.sleep(2000);
		driver=new ChromeDriver(chromeOptions);
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		
		
		
		
	}
	public static void disableimagesfirefox() throws InterruptedException
	{
		//image hiding in website using HashMap -in FireFox Browser
				FirefoxOptions firefoxoptions=new FirefoxOptions();
				System.out.println("Firefox Browser");
				Thread.sleep(2000);
				Map <String,Object> prefs1= new HashMap<String,Object>();
				prefs1.put("profile.managed_default_content_settings.images", 2);
				//firefoxoptions.setExperimentalOption("prefs1", prefs1);
				firefoxoptions.addPreference("permissions.default.image", 2);
				Thread.sleep(2000);
				driver=new FirefoxDriver(firefoxoptions);
				Thread.sleep(2000);
				driver.manage().window().maximize();
				Thread.sleep(2000);
				driver.get("https://www.amazon.in");
				Thread.sleep(2000);
				System.out.println("Firefox Printed with no image");
	}
	
	public static void disableimagesedge() throws InterruptedException
	{
	EdgeOptions edgeOptions=new EdgeOptions();
	Map<String,Object> prefs3=new HashMap<String,Object>();
	prefs3.put ("profile.managed_default_content_settings.images",2);
	edgeOptions.setExperimentalOption("prefs3",prefs3);
	Thread.sleep(2000);
	driver=new EdgeDriver(edgeOptions);
	Thread.sleep(2000);
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get("https://www.amazon.in");
	Thread.sleep(2000);
	System.out.println("Edge Browser Printed with no image");

	}
}
