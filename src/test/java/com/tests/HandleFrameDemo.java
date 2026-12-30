package com.tests;

import java.lang.invoke.StringConcatFactory;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrameDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/iframe");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		//Below 2 steps, checked whether without switching to frame,whether able to print the text.But not able to
		//String text=driver.findElement(By.id("tinymce")).getText();
		//System.out.println("checking to see if text get printed when switch to iframe not used: "+ text);
//Now switching to the frame
		driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
		Thread.sleep(3000);
		String text=driver.findElement(By.id("tinymce")).getText();
		System.out.println("checking to see if text get printed when switch to iframe was used: "+ text);
		Thread.sleep(3000);
//Next is clearing the content from the iframe and sending a different value.
		driver.findElement(By.id("tinymce")).clear();
		System.out.println("clearing iframe: "+ text);
		Thread.sleep(5000);
		driver.findElement(By.id("tinymce")).sendKeys("TestingInstinct");
		System.out.println("new value in iframe: ");
		Thread.sleep(5000);
//Switching the control to the main document
		driver.switchTo().defaultContent();
		String text2=driver.findElement(By.xpath("//h3")).getText();
		Thread.sleep(3000);
		System.out.println("The out of frame text got printed-The main page text"+text2);
	}

}
