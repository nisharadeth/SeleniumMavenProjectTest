package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://letcode.in/button");
		driver.manage().window().maximize();
		boolean disabledvalue=driver.findElement(By.id("isDisabled")).isEnabled();
		
		System.out.println("The Enabled value is ? " +  disabledvalue);

	}

}
