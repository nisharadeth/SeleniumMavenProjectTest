package com.tests;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScreenshotOfWebElement {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver =new ChromeDriver();
		
		driver.get("https://saucedemo.com");
		driver.manage().window().maximize();
		WebElement loginbutton=driver.findElement(By.id("login-button"));
		File source=loginbutton.getScreenshotAs(OutputType.FILE);
		File destination= new File("./Screenshots/login.png");
		FileUtils.copyFile(source,destination);
	    
	  
		System.out.println("findout login button");
		
	

	}

}
