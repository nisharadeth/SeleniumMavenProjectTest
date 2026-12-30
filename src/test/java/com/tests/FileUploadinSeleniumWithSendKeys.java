package com.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadinSeleniumWithSendKeys {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://admin:admin@the-internet.herokuapp.com/upload");
		//Upload a file from your file system/Computer
		driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\Nishara\\Videos\\Captures\\jpeg_43-2.jpg");
		System.out.println("File has chosen in UI");
		//Upload a file save in the Upload folder in the project.

	}

}
