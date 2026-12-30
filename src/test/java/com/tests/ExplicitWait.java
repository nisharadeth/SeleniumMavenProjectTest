package com.tests;

import java.security.Identity;
import java.sql.Driver;
import java.time.Duration;

import javax.print.attribute.standard.JobHoldUntil;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.description.modifier.Visibility;

public class ExplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.baeldung.com/");
		driver.manage().window().maximize();
		
		//For Implicit Wait code just below ChromeDriver driver=new ChromeDriver();
	       //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      
		//For ExplicitWaits
		//WebElement textmessage=new WebDriverWait(driver,Duration.ofSeconds(15)).
		//until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
	
	System.out.println("Before explicit wait");
	WebElement textmessage=new WebDriverWait(driver,Duration.ofSeconds(25)).
	until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Start Here")));
	System.out.println("before click");
	textmessage.click();
	System.out.println("after explicit wait and click");
	} }



