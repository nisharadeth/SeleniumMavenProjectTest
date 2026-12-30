package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.letcode.in/radio");
		driver.manage().window().maximize();
		boolean selectedvalue=driver.findElement(By.id("notfoo")).isSelected();
		System.out.println("Radio Button is selected ?" +selectedvalue );
	}

}
