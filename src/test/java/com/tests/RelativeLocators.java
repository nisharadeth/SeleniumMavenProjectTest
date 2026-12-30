package com.tests;

import java.awt.LinearGradientPaint;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v129.tethering.Tethering;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
//To print something above a particular thing.		
		By backpack=RelativeLocator.with(By.tagName("div")).above(By.xpath("(//div[@class='inventory_item_desc'])[1]"));
		System.out.println("The product name is :  "+ driver.findElement(backpack).getText());
Thread.sleep(3000);	
//To print something below a particular thing.	
By tshirt=RelativeLocator.with(By.tagName("div")).below(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[1]"));
		System.out.println("The chosen 2nd product name is : " + driver.findElement(tshirt).getText());
//To print something left to a particular thing.	
By price=RelativeLocator.with(By.tagName("div")).toLeftOf(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']"));
System.out.println("The price near add to cart is " + driver.findElement(price).getText());
//To print something right to a particular thing
By AddtoCart=RelativeLocator.with(By.tagName("button")).toRightOf(By.xpath("(//div[@class='inventory_item_price'])[1]"));
System.out.println("Print add to cart which is one right side to the price :"  + driver.findElement(AddtoCart).getText());
//To print something right to a particular thing	
Thread.sleep(2000);
By price1=RelativeLocator.with(By.tagName("div")).near(By.xpath("(//button[text()='Add to cart'])[1]"));
System.out.println("Print price near to the Add to cart :"  + driver.findElement(price1).getText());	

//Chaining of RelativeLocator locator
By price2=RelativeLocator.with(By.tagName("div")).near(By.xpath("(//button[text()='Add to cart'])[1]")).below(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[1]"));
System.out.println("chaining :"  + driver.findElement(price2).getText());	
	}

}
