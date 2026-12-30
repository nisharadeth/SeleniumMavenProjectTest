package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HandleSSLCertificateError {
	static WebDriver driver=new ChromeDriver();
	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		handleSSLErrorInChrome ();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://self-signed.badssl.com");
		System.out.println("Chrome based Browser Printed");
		
		handleSSLErrorinFirefox();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://self-signed.badssl.com");
		System.out.println("Firefox based Browser Printed");
		
		handleSSLErrorEdge();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://self-signed.badssl.com");
		System.out.println("Edge based Browser Printed");

	}
	public static void handleSSLErrorInChrome ()
	{
		ChromeOptions chrmOptions=new ChromeOptions();
		chrmOptions.setAcceptInsecureCerts(true);
	driver=new ChromeDriver(chrmOptions);
		
	}

	public static void handleSSLErrorinFirefox()
	{
		FirefoxOptions fireffoxOptions= new FirefoxOptions();
		fireffoxOptions.setAcceptInsecureCerts(true);
		driver=new FirefoxDriver(fireffoxOptions);
	}
	
	public static void handleSSLErrorEdge()
	{
		EdgeOptions edgeoptions=new EdgeOptions();
		edgeoptions.setAcceptInsecureCerts(true);
		driver=new EdgeDriver(edgeoptions);
		
	}
	
	
	
}
