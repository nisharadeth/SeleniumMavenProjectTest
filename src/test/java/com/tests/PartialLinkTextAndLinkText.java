package com.tests;

import java.io.ObjectInputStream.GetField;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Sleeper;

public class PartialLinkTextAndLinkText {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.google.com");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.partialLinkText("Abo")).click();
driver.switchTo().newWindow(WindowType.TAB);
driver.get("https://www.google.com");
Thread.sleep(2000);
driver.findElement(By.linkText("About")).click();
	}

}
