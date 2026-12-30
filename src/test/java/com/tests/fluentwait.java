package com.tests;

import java.time.Duration;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


public class fluentwait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		System.out.println("Chrome driver launch");
		Thread.sleep(5000);
		driver.get("https://www.baeldung.com/");
		System.out.println("Browser Opened");
		System.out.println("Before clicking start, there's a delay, trying to fix that with fluent wait");
		Wait<WebDriver> wait
        = new FluentWait<WebDriver>(driver)
        	    .withTimeout(Duration.ofSeconds(50))
        	    .pollingEvery(Duration.ofSeconds(1))
        	    .ignoring(NoSuchElementException.class);
		   WebElement element = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                    By.linkText("Start Here")));
		   //driver.findElement(By.linkText("Start Here")).click();
		System.out.println("After clciking start");
	
driver.manage().window().maximize();

	}


	

	

}
