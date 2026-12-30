package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String heading =driver.findElement(By.xpath("//div[@class='login_logo']")).getText();
System.out.println("Heading of the webpage is:"+ heading);
driver.findElement(By.id("login-button")).click();
driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
System.out.println("Error Message one hitting Login Button is:"+ driver.findElement(By.xpath("//h3[@data-test='error']")).getText());
driver.quit();
	}

}
