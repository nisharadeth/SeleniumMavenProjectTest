package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Sleeper;

public class CreateNewTabAndWindow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.get("https://saucedemo.com");
        System.out.println("Printing title of website:"+driver.getTitle());
        Thread.sleep(2000);
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://saucedemo.com");
        System.out.println("This window has title:"+driver.getTitle());
        System.out.println("Get the URL of the page:"+driver.getCurrentUrl());
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.youtube.com");
        System.out.println("The title of new Window is:"+driver.getTitle());
        System.out.println("This URL of new Window is:"+driver.getCurrentUrl());
	}

}
