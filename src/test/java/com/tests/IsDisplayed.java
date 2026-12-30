package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		driver.manage().window().maximize();
		boolean displayedvalue=driver.findElement(By.id("login-button")).isDisplayed();
System.out.println("The value for Login Button displayed is "+ displayedvalue);//Button displayed?:true
	}

}
