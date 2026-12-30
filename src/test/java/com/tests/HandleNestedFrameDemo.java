package com.tests;

import java.lang.invoke.StringConcatFactory;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleNestedFrameDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/nested_frames");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(34));
	Thread.sleep(3000);
	//To switch to the main frame, which has 3 sub frames
	driver.switchTo().frame(driver.findElement(By.name("frame-top")));
	Thread.sleep(3000);
	//Switch to the first frame, which is on the left and is within the main frame called frame-top here.
	driver.switchTo().frame(driver.findElement(By.name("frame-left")));
	//Thread.sleep(3000);
	//driver.switchTo().frame("frame-left");
	Thread.sleep(3000);
	String text=driver.findElement(By.tagName("body")).getText();
	Thread.sleep(3000);
	System.out.println("Text of first left most frame is:"+ text);
	//Inorder to switch to middle frame from LEFT frame,first have to switch to Parent Frame,
	//then switch to middle frame. here it's marked by index=1 ,which is frame(1).
	driver.switchTo().parentFrame();
	driver.switchTo().frame(1);
	System.out.println("Text of Middle Frame is : "+  driver.findElement(By.tagName("body")).getText());
	//Similarly to switch to right frame
	driver.switchTo().parentFrame();
	driver.switchTo().frame(2);
	System.out.println("The text in right frame is: "+ driver.findElement(By.tagName("body")).getText());
	//Inorder to switch to bottom frame which is not part of top frame, 
	//need to switch to defaultContent first instead of switchTo ParentFrame or switch to WebPage.
	driver.switchTo().defaultContent();
	driver.switchTo().frame(driver.findElement(By.name("frame-bottom")));
	System.out.println("The text in bottom frame is: "+ driver.findElement(By.tagName("body")).getText());
	
	   }
	}