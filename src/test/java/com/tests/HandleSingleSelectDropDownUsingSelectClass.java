package com.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class HandleSingleSelectDropDownUsingSelectClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Select select= new Select(driver.findElement(By.id("oldSelectMenu")));
		Thread.sleep(2000);
		select.selectByIndex(1);
		Thread.sleep(2000);
        select.selectByValue("3");
        Thread.sleep(2000);
        select.selectByVisibleText("Yellow");
        Thread.sleep(2000);
        driver.close();
	}

}
