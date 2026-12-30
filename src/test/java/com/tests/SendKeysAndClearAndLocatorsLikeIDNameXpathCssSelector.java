package com.tests;

import java.security.Identity;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Sleeper;

public class SendKeysAndClearAndLocatorsLikeIDNameXpathCssSelector {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://saucedemo.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		WebElement password = driver.findElement(By.name("password"));
				password.sendKeys("secret_sauce");
		driver.findElement(By.id("user-name")).clear();	
		Thread.sleep(2000);
		password.clear();

		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
		
	driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("secret_sauce");
	}

}
