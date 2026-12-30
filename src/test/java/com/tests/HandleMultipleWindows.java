package com.tests;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v129.tethering.Tethering;

public class HandleMultipleWindows {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText());
		Thread.sleep(2000);
		System.out.println("The title of the current Page is:" +driver.getTitle());
		Thread.sleep(2000);
		WebElement titleandheading=driver.findElement(By.linkText("Click Here"));
		titleandheading.click();
		Thread.sleep(2000);
		System.out.println("Link Clicked and New Window Opened");
		Thread.sleep(2000);
		Set <String> windowhandles=driver.getWindowHandles();
		Thread.sleep(2000);
		System.out.println("window handles are : "+ windowhandles);
		Thread.sleep(2000);
		Iterator<String> iterator=windowhandles.iterator();
		Thread.sleep(2000);
		String parentWindowString=iterator.next();
		Thread.sleep(2000);
		String childWindowString=iterator.next();
		Thread.sleep(2000);
		driver.switchTo().window(childWindowString);
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//h3[text()='New Window']")).getText());
		Thread.sleep(2000);
		System.out.println("Title of the window printed: " + driver.getTitle());
		Thread.sleep(2000);
		driver.switchTo().window(parentWindowString);
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText());
		Thread.sleep(2000);
		System.out.println("The title of the current Page is:" +driver.getTitle());
		driver.quit();
	

			

	}

}
