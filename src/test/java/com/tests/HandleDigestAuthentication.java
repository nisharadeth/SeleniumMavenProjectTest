package com.tests;

import javax.imageio.spi.RegisterableService;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class HandleDigestAuthentication {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://admin:admin@the-internet.herokuapp.com/digest_auth");
Thread.sleep(2000);
System.out.println("1st method-Chrome Browser Value Printing");
driver.close();

WebDriver driver2=new FirefoxDriver();
driver2.get("https://admin:admin@the-internet.herokuapp.com/digest_auth");
Thread.sleep(2000);
System.out.println("1st method-Firefox Browser Value Printing");
driver.close();

Thread.sleep(2000);
WebDriver driver3=new EdgeDriver();
System.out.println("1st method-Edge Browser Before Value Printing");
Thread.sleep(2000);
driver3.get("https://admin:admin@the-internet.herokuapp.com/digest_auth");
Thread.sleep(2000);
System.out.println("1st method-Edge Browser after Value Printing");
driver.close();

//There is a second method that will work for Chrome and Edge only for handling Digest Authentication
((HasAuthentication)driver).register(UsernameAndPassword.of("admin", "admin"));
driver.get("https://the-internet.herokuapp.com/digest_auth");
Thread.sleep(2000);
System.out.println("2nd method-Chrome Browser Value Printing");
driver.close();




	}

}
