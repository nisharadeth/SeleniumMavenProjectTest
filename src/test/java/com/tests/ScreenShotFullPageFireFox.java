package com.tests;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ScreenShotFullPageFireFox {

    public static void main(String[] args) throws IOException, InterruptedException {

        WebDriver driver = new FirefoxDriver();

        driver.get("https://amazon.in/");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        File source =
                ((FirefoxDriver) driver).getFullPageScreenshotAs(OutputType.FILE);

        //new File("./Screenshots").mkdirs();

        File destination =
                new File("./Screenshots/amazonfullscreenfirefox.png");

        FileUtils.copyFile(source, destination);

        System.out.println("Screenshot saved successfully");

        driver.quit();
   
    		  
      
    }
}