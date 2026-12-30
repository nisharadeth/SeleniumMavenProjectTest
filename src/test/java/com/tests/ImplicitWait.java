package com.tests;

import java.lang.classfile.instruction.NewMultiArrayInstruction;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		System.out.println("Browser Opened");
		driver.get("https://www.baeldung.com/");
		driver.findElement(By.linkText("Start Here")).click();
		System.out.println("After clciking start");
	
driver.manage().window().maximize();

	}
	
	

	

}
