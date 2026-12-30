package com.tests;



import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Collections;

import org.openqa.selenium.WebDriver;


public class DisableInfoBarChrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions chromeOptions=new ChromeOptions();
		//This line is used to hide the "Chrome is being controlled by automated test software" message that appears when Selenium opens Chrome.
		//"enable-automation"

/*This is a Chrome startup switch that Selenium normally adds automatically.

When Chrome starts with this switch, you'll often see:

Chrome is being controlled by automated test software

and websites may detect that the browser is being automated.

excludeSwitches

Tells Chrome:

"Don't use the following startup switches."*/
		chromeOptions.setExperimentalOption("excludeSwitches",Collections.singletonList("enable-automation"));
		WebDriver driver =new ChromeDriver(chromeOptions);
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
	}

}
