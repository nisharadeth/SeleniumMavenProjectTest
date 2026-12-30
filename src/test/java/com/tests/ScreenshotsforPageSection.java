package com.tests;

import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class ScreenshotsforPageSection {

	public static void main(String[] args) throws IOException {
				// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		driver.manage().window().maximize();
		WebElement logincontainer=driver.findElement(By.id("login_button_container"));
		
		File source =logincontainer.getScreenshotAs(OutputType.FILE);
		File destination =new File("./Screenshots/loginContainerSS.png");
		FileUtils.copyFile(source,destination);
		
		
		

	}

}
