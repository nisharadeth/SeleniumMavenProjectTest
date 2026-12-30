package com.tests;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureTitleAndURL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://saucedemo.com/");
		//@Nullable
		//String titleValue = driver.getTitle();
		//System.out.println("Title is :" +titleValue);
		System.out.println("Title is:"+ driver.getTitle());
		String urlValue=driver.getCurrentUrl();
		System.out.println("Current URL is:" + urlValue);

	}

}
