package com.tests;

import java.nio.file.ClosedDirectoryStreamException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseAndQuit {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://youtube.com");
		Thread.sleep(3000);
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://youtube.com");
		System.out.println("Youtube Site Printed"+driver.getTitle());
		driver.close();
		driver.quit();
		

	}

}
