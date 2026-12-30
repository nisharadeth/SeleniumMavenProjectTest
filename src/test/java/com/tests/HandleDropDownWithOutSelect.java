package com.tests;

import java.security.cert.CertStoreSpi;
import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDropDownWithOutSelect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.jquery-az.com/bootstrap4/demo.php?ex=79.0_1");
		driver.manage().window().maximize();
driver.findElement(By.id("btnDropdownDemo")).click();
List<WebElement> dropdownOptionsList = driver.findElements(By.xpath("//div[@class='dropdown-menu show']//a"));
for(int i=0;i<dropdownOptionsList.size();i++)
{
	System.out.println("Elements in the WebElement are :" + dropdownOptionsList.get(i).getText());
	if(dropdownOptionsList.get(i).getText().contains("CSS"))
	{
	dropdownOptionsList.get(i).click();
	break;
	}
	
}
 }
}
