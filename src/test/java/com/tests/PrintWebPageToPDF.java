package com.tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Pdf;
import org.openqa.selenium.PrintsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.print.PrintOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class PrintWebPageToPDF {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
	//If run with ChromeDriver can use below 2 Commented (This is 1st method)
		//Pdf pdf=driver.print(new PrintOptions());
		//Path printPage = Paths.get("./Screenshots/FromeChrome.pdf");
	//If run with WebDriver can use below 2 Commented , where PrintsPage Type Cast was used (This is 2nd method)
		//Pdf pdf=((PrintsPage) driver).print(new PrintOptions());
		//Path printPage = Paths.get("./Screenshots/FromChromeAfterCast.pdf");
	//If run with WebDriver can use below 2 Commented where 'RemoteWebDriver' Type Cast was used (This is 3rd method)
		Pdf pdf=((RemoteWebDriver) driver).print(new PrintOptions());
		Path printPage=Paths.get("./ScreenShots/ChromePrintUsingRemoteDriver.pdf");
		Files.write(printPage, OutputType.BYTES.convertFromBase64Png(pdf.getContent()));
		
		
	}

}
