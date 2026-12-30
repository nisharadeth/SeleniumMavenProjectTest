package com.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleMultipleSelectDropDownUsingSelectClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		Select select =new Select(driver.findElement(By.id("cars")));
		Thread.sleep(2000);
		select.selectByIndex(0);
		Thread.sleep(2000);
		select.selectByValue("opel");
		Thread.sleep(2000);
		select.selectByVisibleText("Saab");
		Thread.sleep(2000);
		select.deselectByIndex(0);
		Thread.sleep(2000);
		select.deselectByValue("opel");
		Thread.sleep(2000);
		select.deselectByVisibleText("Saab");
		Thread.sleep(2000);
		
			}

}
