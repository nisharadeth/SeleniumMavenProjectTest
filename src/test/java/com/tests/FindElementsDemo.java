package com.tests;

import java.lang.classfile.AnnotationValue.OfAnnotation;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import net.bytebuddy.implementation.bytecode.ByteCodeAppender.Size;

public class FindElementsDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		List <WebElement> amazonlinks=driver.findElements(By.tagName("a"));
		Thread.sleep(2000);
		int length= amazonlinks.size();
		System.out.println("Size Of WebElement list is:"+ length);
		
		for (int i=0; i<length-1 ;i++)
		{
		System.out.println(amazonlinks.get(i).getText());	
		}
	}

}
